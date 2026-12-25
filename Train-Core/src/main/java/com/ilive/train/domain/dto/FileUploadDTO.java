package com.ilive.train.domain.dto;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Builder;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@ApiModel(description = "文件上传信息DTO")
public class FileUploadDTO {

    @ApiModelProperty(value = "文件类型", example = "document")
    private String type="document";

    @ApiModelProperty(value = "传输方式", example = "local_file")
    private String transfer_method="local_file";

    @ApiModelProperty(value = "文件URL", example = "")
    private String url="";

    @ApiModelProperty(value = "上传文件ID", example = "253333ad-af3c-489e-a46e-42908954ac42")
    private String upload_file_id;
}
