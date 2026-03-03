package com.ruoyi.common;

import com.baomidou.mybatisplus.core.metadata.IPage;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.util.List;

/**
 * 分页响应结果
 *
 * @author ruoyi
 */
@Data
public class PageResult<T> implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /** 总记录数 */
    private long total;

    /** 列表数据 */
    private List<T> rows;

    /** 状态码 */
    private int code;

    /** 消息 */
    private String msg;

    public PageResult() {
    }

    public PageResult(List<T> rows, long total) {
        this.rows = rows;
        this.total = total;
        this.code = 200;
        this.msg = "查询成功";
    }

    public static <T> PageResult<T> build(IPage<T> page) {
        return new PageResult<>(page.getRecords(), page.getTotal());
    }

    public static <T> PageResult<T> build(List<T> list, long total) {
        return new PageResult<>(list, total);
    }
}
