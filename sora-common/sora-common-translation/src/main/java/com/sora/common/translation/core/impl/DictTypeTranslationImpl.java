package com.sora.common.translation.core.impl;

import lombok.AllArgsConstructor;
import com.sora.common.core.service.DictService;
import com.sora.common.core.utils.StringUtils;
import com.sora.common.translation.annotation.TranslationType;
import com.sora.common.translation.constant.TransConstant;
import com.sora.common.translation.core.TranslationInterface;

/**
 * 字典翻译实现
 *
 * @author Lion Li
 */
@AllArgsConstructor
@TranslationType(type = TransConstant.DICT_TYPE_TO_LABEL)
public class DictTypeTranslationImpl implements TranslationInterface<String> {

    private final DictService dictService;

    @Override
    public String translation(Object key, String other) {
        if (key instanceof String dictValue && StringUtils.isNotBlank(other)) {
            return dictService.getDictLabel(other, dictValue);
        }
        return null;
    }
}
