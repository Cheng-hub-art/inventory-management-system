package com.ychs.web.supplier.service.Impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ychs.web.supplier.entity.Supplier;
import com.ychs.web.supplier.mapper.SupplierMapper;
import com.ychs.web.supplier.service.SupplierService;
import org.springframework.stereotype.Service;

@Service
public class SupplierServiceImpl extends ServiceImpl<SupplierMapper, Supplier> implements SupplierService {
}