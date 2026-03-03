package com.ruoyi.common;

import lombok.Data;

/**
 * 分页查询参数
 *
 * @author ruoyi
 */
@Data
public class PageQuery {

    /** 当前页码 */
    private Integer pageNum = 1;

    /** 每页大小 */
    private Integer pageSize = 10;

    /** 排序列 */
    private String orderByColumn;

    /** 排序方向（asc/desc） */
    private String isAsc = "asc";
}
