package com.wzx.aistudy.common;


import com.wzx.aistudy.exception.BusinessException;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import com.wzx.aistudy.constant.ErrorCode;

public class PageUtils {


    private static final int MAX_SIZE = 100;


    public static Pageable createPage(
            int page,
            int size) {


        if (page < 0) {

            throw new BusinessException(
                    ErrorCode.PARAM_ERROR,
                    "页码不能小于0"
            );
        }


        if (size <= 0 || size > MAX_SIZE) {

            throw new BusinessException(
                    ErrorCode.PARAM_ERROR,
                    "分页大小必须在1-100之间"
            );

        }


        return PageRequest.of(
                page,
                size
        );

    }



    public static Pageable createPageWithSort(
            int page,
            int size,
            String field) {


        if (page < 0) {

            throw new BusinessException(
                    ErrorCode.PARAM_ERROR,
                    "页码不能小于0"
            );

        }


        if (size <= 0 || size > MAX_SIZE) {

            throw new BusinessException(
                    ErrorCode.PARAM_ERROR,
                    "分页大小必须在1-100之间"
            );

        }


        return PageRequest.of(
                page,
                size,
                Sort.by(field).descending()
        );

    }

}