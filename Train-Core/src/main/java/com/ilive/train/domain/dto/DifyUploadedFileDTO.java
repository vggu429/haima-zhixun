package com.ilive.train.domain.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * Dify已上传文件信息DTO
 * 用于在聊天请求中传递已上传的文件信息
 * 支持远程URL和本地上传文件两种方式
 *
 * @author YourName
 * @since 1.0.0
 */
@Data
@ApiModel(description = "Dify已上传文件信息DTO，用于在聊天请求中传递已上传的文件信息，支持远程URL和本地上传文件两种方式")
public class DifyUploadedFileDTO {

    /**
     * 文件类型
     * 默认值为"image"，表示图片类型
     * 可根据实际需求设置为"text"、"audio"、"video"等其他类型
     */
    @ApiModelProperty(
        value = "文件类型，默认值为image，表示图片类型。可根据实际需求设置为text、audio、video等其他类型",
        example = "image"
    )
    private String type = "image";

    /**
     * 文件传输方式
     * 支持两种方式：
     * 1. "remote_url" - 远程URL方式，需要提供url字段
     * 2. "local_file" - 本地上传文件方式，需要提供upload_file_id字段
     */
    @ApiModelProperty(
        value = "文件传输方式，支持两种方式：remote_url(远程URL方式，需要提供url字段) 和 local_file(本地上传文件方式，需要提供upload_file_id字段)",
        example = "remote_url 或 local_file"
    )
    private String transfer_method = "remote_url";

    /**
     * 文件URL地址
     * 当transfer_method设置为"remote_url"时必须提供此字段
     * 表示可以直接访问的文件URL地址
     */
    @ApiModelProperty(
        value = "文件URL地址，当transfer_method设置为remote_url时必须提供此字段，表示可以直接访问的文件URL地址",
        example = "https://example.com/uploads/image.jpg"
    )
    private String url;

    /**
     * 上传文件ID
     * 当transfer_method设置为"local_file"时必须提供此字段
     * 该ID来自于文件上传接口的返回结果
     */
    @ApiModelProperty(
        value = "上传文件ID，当transfer_method设置为local_file时必须提供此字段，该ID来自于文件上传接口的返回结果",
        example = "file_id_from_upload_api"
    )
    private String upload_file_id;
}
