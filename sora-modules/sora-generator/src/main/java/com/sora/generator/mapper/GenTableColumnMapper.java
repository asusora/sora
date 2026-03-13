package com.sora.generator.mapper;

import com.baomidou.mybatisplus.annotation.InterceptorIgnore;
import com.sora.common.mybatis.core.mapper.BaseMapperPlus;
import com.sora.generator.domain.GenTableColumn;

/**
 * 业务字段 数据层
 *
 * @author Lion Li
 */
@InterceptorIgnore(dataPermission = "true")
public interface GenTableColumnMapper extends BaseMapperPlus<GenTableColumn, GenTableColumn> {

}
