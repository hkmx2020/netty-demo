package com.hkmx.protobuf.entity;

import com.hkmx.protobuf.annotation.ProtoBuf;
import com.hkmx.protobuf.protoentity.OtherDataBuf;
import io.protostuff.Tag;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * @author mao xing wen
 * @version 1.0
 * @date 2022/4/20 11:16
 * @description 电压数据对象
 */
@ProtoBuf(target = OtherDataBuf.OtherData.class)
@Data
@AllArgsConstructor
@NoArgsConstructor
public class ReportOtherData {

    @Tag(1)
    private List<CellVolMsg> cellVolMsg;

    @Tag(2)
    private List<TempProbeMsg> tempProbeMsg;

}
