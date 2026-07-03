package com.taolegou.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.taolegou.common.exception.BizIllegalException;
import com.taolegou.common.utils.BeanUtils;
import com.taolegou.domain.dto.ItemDTO;
import com.taolegou.domain.dto.OrderDetailDTO;
import com.taolegou.domain.po.Item;
import com.taolegou.mapper.ItemMapper;
import com.taolegou.service.IItemService;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.List;

/**
 * <p>
 * 商品表 服务实现类
 * </p>
 *
 * @author 虎哥
 */
@Service
public class ItemServiceImpl extends ServiceImpl<ItemMapper, Item> implements IItemService {

    @Override
    public void deductStock(List<OrderDetailDTO> items) {
        String sqlStatement = "com.taolegou.mapper.ItemMapper.updateStock";
        boolean r = false;
        try {
            r = executeBatch(items, (sqlSession, entity) -> sqlSession.update(sqlStatement, entity));
        } catch (Exception e) {
            throw new BizIllegalException("更新库存异常，可能是库存不足!", e);
        }
        if (!r) {
            throw new BizIllegalException("库存不足！");
        }
    }

    @Override
    public List<ItemDTO> queryItemByIds(Collection<Long> ids) {
        return BeanUtils.copyList(listByIds(ids), ItemDTO.class);
    }
}
