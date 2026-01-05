var billCode = null;
var productName = null;
var productUnit = null;
var productCount = null;
var totalPrice = null;
var saveBtn = null;
var backBtn = null;

function priceReg (value){
    value = value.replace(/[^\d.]/g,"");  //清除"数字"和"."以外的字符
    value = value.replace(/^\./g,"");  //验证第一个字符是数字而不是.
    value = value.replace(/\.{2,}/g,"."); //只保留第一个. 清除多余的.
    value = value.replace(".","$#$").replace(/\./g,"").replace("$#$",".");//去掉特殊符号￥
    if(value.indexOf(".")>0){
        value = value.substring(0,value.indexOf(".")+3);
    }
    return value;
}

$(function(){
    console.log("页面加载完成");

    billCode = $("#billCode");
    productName = $("#productName");
    productUnit = $("#productUnit");
    productCount = $("#productCount");
    totalPrice = $("#totalPrice");
    saveBtn = $("#save");
    backBtn = $("#back");

    // 初始化提示
    billCode.next().html("*");
    productName.next().html("*");
    productUnit.next().html("*");
    productCount.next().html("*");
    totalPrice.next().html("*");

    // 验证逻辑
    productName.on("focus",function(){
        validateTip(productName.next(),{"color":"#666666"},"* 请输入商品名称",false);
    }).on("blur",function(){
        if(productName.val() != null && productName.val() != ""){
            validateTip(productName.next(),{"color":"green"},"✓",true);
        }else{
            validateTip(productName.next(),{"color":"red"},"✗ 商品名称不能为空",false);
        }
    });

    productUnit.on("focus",function(){
        validateTip(productUnit.next(),{"color":"#666666"},"* 请输入商品单位",false);
    }).on("blur",function(){
        if(productUnit.val() != null && productUnit.val() != ""){
            validateTip(productUnit.next(),{"color":"green"},"✓",true);
        }else{
            validateTip(productUnit.next(),{"color":"red"},"✗ 单位不能为空",false);
        }
    });

    productCount.on("blur",function(){
        this.value = priceReg(this.value);
    });

    totalPrice.on("blur",function(){
        this.value = priceReg(this.value);
    });

    // 保存按钮点击事件 - 修复版本
    saveBtn.on("click",function(){
        console.log("保存按钮点击");

        // 触发验证
        productName.blur();
        productUnit.blur();

        // 简单验证
        var nameValid = productName.attr("validateStatus") == "true";
        var unitValid = productUnit.attr("validateStatus") == "true";

        if(nameValid && unitValid){
            if(confirm("确定保存修改吗？")){
                console.log("提交表单");
                $("#billForm").submit();
            }
        } else {
            alert("请正确填写商品名称和单位！");
        }
    });

    // 返回按钮 - 修复版本
    backBtn.on("click",function(){
        console.log("返回按钮点击");
        // 直接返回订单列表页面
        window.location.href = "/billlist";
    });
});