package com.ruoyi.system.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 访客进出记录对象 sys_visit_record
 * 
 * @author ruoyi
 * @date 2025-12-29
 */
public class SysVisitRecord extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 记录ID */
    private Long recordId;

    /** 访客ID */
    @Excel(name = "访客ID")
    private Long visitorId;

    /** 入场时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "入场时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date checkInTime;

    /** 离场时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "离场时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date checkOutTime;

    /** 状态（0在场 1已离开） */
    @Excel(name = "状态", readConverterExp = "0=在场,1=已离开")
    private String status;

    /** 被访人姓名 */
    @Excel(name = "被访人姓名")
    private String hostName;

    /** 被访人电话 */
    @Excel(name = "被访人电话")
    private String hostPhone;

    /** 被访单位/部门 */
    @Excel(name = "被访单位/部门")
    private String hostUnit;

    /** 访问事由（字典） */
    @Excel(name = "访问事由", readConverterExp = "字=典")
    private String reason;

    /** 事由详情 */
    @Excel(name = "事由详情")
    private String reasonDetail;

    /** 二维码路径 */
    @Excel(name = "二维码路径")
    private String qrCode;

    /** 删除标志（0正常 2删除） */
    private String delFlag;

    public void setRecordId(Long recordId) 
    {
        this.recordId = recordId;
    }

    public Long getRecordId() 
    {
        return recordId;
    }

    public void setVisitorId(Long visitorId) 
    {
        this.visitorId = visitorId;
    }

    public Long getVisitorId() 
    {
        return visitorId;
    }

    public void setCheckInTime(Date checkInTime) 
    {
        this.checkInTime = checkInTime;
    }

    public Date getCheckInTime() 
    {
        return checkInTime;
    }

    public void setCheckOutTime(Date checkOutTime) 
    {
        this.checkOutTime = checkOutTime;
    }

    public Date getCheckOutTime() 
    {
        return checkOutTime;
    }

    public void setStatus(String status) 
    {
        this.status = status;
    }

    public String getStatus() 
    {
        return status;
    }

    public void setHostName(String hostName) 
    {
        this.hostName = hostName;
    }

    public String getHostName() 
    {
        return hostName;
    }

    public void setHostPhone(String hostPhone) 
    {
        this.hostPhone = hostPhone;
    }

    public String getHostPhone() 
    {
        return hostPhone;
    }

    public void setHostUnit(String hostUnit) 
    {
        this.hostUnit = hostUnit;
    }

    public String getHostUnit() 
    {
        return hostUnit;
    }

    public void setReason(String reason) 
    {
        this.reason = reason;
    }

    public String getReason() 
    {
        return reason;
    }

    public void setReasonDetail(String reasonDetail) 
    {
        this.reasonDetail = reasonDetail;
    }

    public String getReasonDetail() 
    {
        return reasonDetail;
    }

    public void setQrCode(String qrCode) 
    {
        this.qrCode = qrCode;
    }

    public String getQrCode() 
    {
        return qrCode;
    }

    public void setDelFlag(String delFlag) 
    {
        this.delFlag = delFlag;
    }

    public String getDelFlag() 
    {
        return delFlag;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("recordId", getRecordId())
            .append("visitorId", getVisitorId())
            .append("checkInTime", getCheckInTime())
            .append("checkOutTime", getCheckOutTime())
            .append("status", getStatus())
            .append("hostName", getHostName())
            .append("hostPhone", getHostPhone())
            .append("hostUnit", getHostUnit())
            .append("reason", getReason())
            .append("reasonDetail", getReasonDetail())
            .append("qrCode", getQrCode())
            .append("delFlag", getDelFlag())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
