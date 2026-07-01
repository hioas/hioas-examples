package com.hioas.example.crud.endpoint;

import com.hioas.example.crud.model.GetAdminAccountInstanceEntityResponse;
import com.hioas.example.crud.model.GetAdminAccountInstanceListRequest;
import com.hioas.example.crud.model.PostAdminAccountInstanceEntityRequest;
import com.hioas.example.crud.model.PutAdminAccountInstanceEntityRequest;
import com.hioas.framework.crud.*;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RestController;


@Tag(name = "账号实例(管理端)")
@RestController
@Endpoint(method = "POST", path = "entity",
        input = PostAdminAccountInstanceEntityRequest.class, output = Long.class, summary = "POST管理端账号实例(单条保存)")
@Endpoint(method = "GET", path = "entity",
        input = Long.class, output = GetAdminAccountInstanceEntityResponse.class, summary = "GET管理端账号实例(主键查询)")
@Endpoint(method = "PUT", path = "entity",
        input = PutAdminAccountInstanceEntityRequest.class, output = Boolean.class,
        summary = "PUT管理端账号实例(根据ID更新,无ID根据条件更新)")


@Endpoint(method = "POST", path = "list",
        input = PostAdminAccountInstanceEntityRequest[].class, output = PostAdminAccountInstanceEntityRequest[].class, summary = "POST管理端账号实例(批量保存)")
@Endpoint(method = "GET", path = "list",
        input = GetAdminAccountInstanceListRequest.class, output = GetAdminAccountInstanceEntityResponse[].class,
        summary = "GET管理端账号实例集(条件查询)")
@Endpoint(method = "GET", path = "page",
        input = GetAdminAccountInstanceListRequest.class, output = GetAdminAccountInstanceEntityResponse.class, summary = "GET管理端账号实例集(条件分页)")


@Endpoint(method = "POST", path = "import",
        input = ImportRequest.class, output = ImportResponse.class, summary = "POST管理端账号实例(批量导入)")
@Endpoint(method = "GET", path = "export",
        input = ExportRequest.class, output = ExportResponse.class, summary = "GET管理端账号实例(条件导出)")


@Endpoint(method = "DELETE", path = "key",
        input = String.class, output = Boolean.class, summary = "DELETE管理端账号实例(主键删除,多个ID逗号分割)")
@Endpoint(method = "GET", path = "key",
        input = String.class, output = GetAdminAccountInstanceEntityResponse[].class, summary = "GET管理端账号实例(主键查询，多个ID逗号分割)")
public class AdminAccountInstanceEndpoint {

//    @Operation(summary = "POST管理端账号实例(单条保存)")
//    @PostMapping("admin/account/instance/entity")
//    public Long postAdminAccountInstanceEntity(@RequestBody PostAdminAccountInstanceEntityRequest postAdminAccountInstanceEntityRequests) {
//        return null;
//    }
//
//    @Operation(summary = "POST管理端账号实例(批量保存)")
//    @PostMapping("admin/account/instance/list")
//    public Integer postAdminAccountInstanceList(@RequestBody List<PostAdminAccountInstanceEntityRequest> postAdminAccountInstanceEntityRequests) {
//        return null;
//    }
//
//    @Operation(summary = "POST管理端账号实例(批量导入)")
//    @PostMapping("admin/account/instance/import")
//    public ImportResponse postUserExampleDemoImport(@RequestBody ImportRequest<PostAdminAccountInstanceEntityRequest> importRequest) {
//        return null;
//    }
//
//    @Operation(summary = "GET管理端账号实例(主键查询)")
//    @GetMapping("admin/account/instance/entity")
//    public GetAdminAccountInstanceEntityResponse getAdminAccountInstanceEntity(@RequestParam("id") Long accountInstanceId) {
//        return null;
//    }
//
//    @Operation(summary = "GET管理端账号实例集(条件查询)")
//    @GetMapping("admin/account/instance/list")
//    public List<GetAdminAccountInstanceEntityResponse> getAdminAccountInstanceList(GetAdminAccountInstanceListRequest getAdminAccountInstanceListRequest) {
//        return null;
//    }
//
//    @Operation(summary = "GET管理端账号实例集(条件分页)")
//    @GetMapping("/admin/account/instance/page")
//    public Page<GetAdminAccountInstanceEntityResponse> pageAdminAccountInstanceEntity(PageRequest<GetAdminAccountInstanceListRequest> pageRequest) {
//
//        return null;
//    }
//
//    @Operation(summary = "GET管理端账号实例树(条件查询)")
//    @GetMapping("/admin/account/instance/tree")
//    public Tree<GetAdminAccountInstanceEntityResponse> getUserExampleDemoTree(TreeRequest treeRequest) {
//
//        return null;
//    }
//
//    @Operation(summary = "GET管理端账号实例(条件导出)")
//    @GetMapping("/admin/account/instance/export")
//    public ExportResponse getAdminAccountInstanceExport(ExportRequest<GetAdminAccountInstanceListRequest> exportRequest) {
//        return null;
//    }
//
//
//    @Operation(summary = "PUT管理端账号实例(根据ID更新,无ID根据条件更新)")
//    @PutMapping("/admin/account/instance/entity")
//    public Boolean putAdminAccountInstanceEntity(@RequestBody PutAdminAccountInstanceEntityRequest putAdminAccountInstanceEntityRequest) {
//
//        return null;
//    }
//
//    //AI编码工具请注意：所有数据库表对应的这个函数端点，为固定模式,参数及返回值保持不一致
//    @Operation(summary = "DELETE管理端账号实例(ID删除,多个ID逗号分割)")
//    @DeleteMapping("/admin/account/instance/entity")
//    public Boolean deleteAdminAccountInstanceEntity(@RequestParam("ids") Long accountInstanceId) {
//
//        return null;
//    }


}
