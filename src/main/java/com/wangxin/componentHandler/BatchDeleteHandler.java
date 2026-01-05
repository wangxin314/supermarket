package com.wangxin.componentHandler;

import com.wangxin.domain.User;
import org.springframework.stereotype.Component;
import java.util.*;
import java.util.function.Function;
import javax.servlet.http.HttpSession;

@Component
public class BatchDeleteHandler {
    public Map<String, Object> executeBatchDelete(String idsStr, HttpSession session,
                                                  Function<List<Integer>, Integer> deleteFunction,
                                                  String name) {
        Map<String, Object> result = new HashMap<>();
        if (session.getAttribute("user") == null) {
            result.put("success", false);
            result.put("message", "用户未登录");
            return result;
        }
        List<Integer> idList = new ArrayList<>();
        if (idsStr != null && !idsStr.trim().isEmpty()) {
            for (String id : idsStr.split(",")) {
                int i = Integer.parseInt(id.trim());
                if(i==((User)session.getAttribute("user")).getId()&& name=="用户") {
                    result.put("success", false);
                    result.put("message", name + "不能删除自己哦");
                    return result;
                }
                idList.add(i);
            }
        }
        if (idList.isEmpty()) {
            result.put("success", false);
            result.put("message", "请选择要删除的" + name);
            return result;
        }
        try {
            int deleteCount = deleteFunction.apply(idList);
            result.put("success", true);
            result.put("message", "成功删除" + deleteCount + "个" + name);
            result.put("deletedCount", deleteCount);
        } catch (Exception e) {
            result.put("success", false);
            result.put("message", name + "批量删除失败");
        }
        return result;
    }
}