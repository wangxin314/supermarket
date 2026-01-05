var billObj;

//订单管理页面上点击删除按钮弹出删除框(billlist.jsp)
function deleteBill(obj){
    $.ajax({
        type:"POST",
        url:path+"/billdelete",
        data:{id: obj.attr("billid")},  // 确保参数名是id
        dataType:"json",
        success:function(data){
            if(data.delResult == "true"){
                cancleBtn();
                alert(data.message||"删除成功！");
                location.reload();
            }else{
                alert("删除失败，请重试");
            }
        },
        error:function(xhr, status, error){
            console.error("请求失败:", status, error);
            cancleBtn();
            alert("删除失败: " + error);
        }
    });
}

// 批量删除函数
function batchDeletebills(){
    // 获取所有选中的复选框
    var checkedBoxes = $('.billCheckbox:checked');

    if (checkedBoxes.length === 0) {
        changeDLGContent("请选择要删除的订单");
        openYesOrNoDLG();
        return;
    }

    // 收集选中的用户ID
    var ids = [];
    var billnames = [];

    checkedBoxes.each(function(){
        var checkbox = $(this);
        var row = checkbox.closest('tr');
        ids.push(checkbox.val());
        billnames.push(row.find('td').eq(2).text().trim());
    });

    billObj = {
        ids: ids,
        billnames: billnames
    };

    var message = "你确定要删除以下订单吗？<br>";
    billnames.forEach(function(billname){
        message += "【" + billname + "】<br>";
    });
    changeDLGContent(message);
    openYesOrNoDLG();
}

// 执行批量删除
function executeBatchDelete(){
    var ids = billObj.ids.join(',');

    $.ajax({
        type: "POST",
        url: "/billbatchDelete",
        data: {
            ids: ids
        },
        dataType: "json",
        success: function(data){
            cancleBtn();
            if(data.success){
                // 删除成功后刷新页面
                alert(data.message);
                location.reload();
            }else{
                alert(data.message);
            }
        },
        error: function(){
            cancleBtn();
            alert("批量删除失败，请稍后重试");
        }
    });
}

// 全选/全不选功能
function toggleSelectAll(){
    var selectAll = $('#selectAll').prop('checked');
    $('.billCheckbox').prop('checked', selectAll);
}


function openYesOrNoDLG(){
    $('.zhezhao').css('display', 'block');
    $('#removeBi').fadeIn();
}

function cancleBtn(){
    $('.zhezhao').css('display', 'none');
    $('#removeBi').fadeOut();
}
function changeDLGContent(contentStr){
    var p = $(".removeMain").find("p");
    p.html(contentStr);
}

$(function(){
    $(".viewBill").on("click",function(){
        var obj = $(this);
        window.location.href=path+"/billview?id="+ obj.attr("billid");
    });

    $(".modifyBill").on("click",function(){
        var obj = $(this);
        window.location.href=path+"/billmodify?id="+ obj.attr("billid");
    });
    $('#no').click(function () {
        cancleBtn();
    });

    $('#yes').click(function () {
        if(billObj&&billObj.ids){
            executeBatchDelete();
        }else {
            deleteBill(billObj);
        }
    });

    $(".deleteBill").on("click",function(){
        billObj=$(this);
        changeDLGContent("你确定要删除订单【"+billObj.attr("billcc")+"】吗？");
        openYesOrNoDLG();
    });

	
	/*$(".deleteBill").on("click",function(){
		var obj = $(this);
		if(confirm("你确定要删除订单【"+obj.attr("billcc")+"】吗？")){
			$.ajax({
				type:"GET",
				url:path+"/bill.do",
				data:{method:"delbill",billid:obj.attr("billid")},
				dataType:"json",
				success:function(data){
					if(data.delResult == "true"){//删除成功：移除删除行
						alert("删除成功");
						obj.parents("tr").remove();
					}else if(data.delResult == "false"){//删除失败
						alert("对不起，删除订单【"+obj.attr("billcc")+"】失败");
					}else if(data.delResult == "notexist"){
						alert("对不起，订单【"+obj.attr("billcc")+"】不存在");
					}
				},
				error:function(data){
					alert("对不起，删除失败");
				}
			});
		}
	});*/

    // 批量删除按钮点击事件
    $('#batchDeleteBtn').on('click', function(){
        batchDeletebills();
    });

    // 全选复选框事件
    $('#selectAll').on('click', function(){
        toggleSelectAll();
    });

    // 单个复选框事件
    $('.billCheckbox').on('click', function(){
        var totalCheckboxes = $('.billCheckbox').length;
        var checkedCheckboxes = $('.billCheckbox:checked').length;

        $('#selectAll').prop('checked', totalCheckboxes === checkedCheckboxes);
    });
});