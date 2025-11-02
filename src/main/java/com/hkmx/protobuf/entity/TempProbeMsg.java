package com.hkmx.protobuf.entity;

import io.protostuff.Tag;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * @author mao xing wen
 * @version 1.0
 * @date 2022/4/20 11:20
 * @description 温度数据对象
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class TempProbeMsg {

    /**
     * 组数据包时的时间
     */
    @Tag(1)
    private Long collectTime;

    /**
     * 组包时最大的 index 号
     */
    @Tag(2)
    private Integer maxIndex;

    /**
     * 电压数据，最大值 65535（表示无效）
     *
     */
    @Tag(3)
    private List<Integer> detail;
}
