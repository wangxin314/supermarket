var providerObj;

//供应商管理页面上点击删除按钮弹出删除框(providerlist.jsp)
function deleteProvider(obj){
	$.ajax({
		type:"GET",
		url:"/providerdelete",
		data:{id:obj.attr("proid")},
		dataType:"json",
		success:function(data){
			if(data.delResult == "true"){//删除成功：移除删除行
				cancleBtn();
                alert(data.message||"删除成功");
                location.reload();
				obj.parents("tr").remove();
			}else if(data.delResult == "false"){//删除失败
				//alert("对不起，删除供应商【"+obj.attr("proname")+"】失败");
				changeDLGContent("对不起，删除供应商【"+obj.attr("proname")+"】失败");
			}else if(data.delResult == "notexist"){
				//alert("对不起，供应商【"+obj.attr("proname")+"】不存在");
				changeDLGContent("对不起，供应商【"+obj.attr("proname")+"】不存在");
			}else{
				//alert("对不起，该供应商【"+obj.attr("proname")+"】下有【"+data.delResult+"】条订单，不能删除");
				changeDLGContent("对不起，该供应商【"+obj.attr("proname")+"】下有【"+data.delResult+"】条订单，不能删除");
			}
		},
		error:function(data){
			//alert("对不起，删除失败");
			changeDLGContent("对不起，删除失败");
		}
	});
}

// 批量删除函数
function batchDeleteProviders(){
    // 获取所有选中的复选框
    var checkedBoxes = $('.providerCheckbox:checked');

    if (checkedBoxes.length === 0) {
        changeDLGContent("请选择要删除的供应商");
        openYesOrNoDLG();
        return;
    }

    // 收集选中的用户ID
    var ids = [];
    var pronames = [];

    checkedBoxes.each(function(){
        var checkbox = $(this);
        var row = checkbox.closest('tr');
        ids.push(checkbox.val());
        pronames.push(row.find('td').eq(2).text().trim());
    });

    providerObj = {
        ids: ids,
        pronames: pronames
    };

    var message = "你确定要删除以下供应商吗？<br>";
    pronames.forEach(function(proname){
        message += "【" + proname + "】<br>";
    });
    changeDLGContent(message);
    openYesOrNoDLG();
}

// 执行批量删除
function executeBatchDelete(){
    var ids = providerObj.ids.join(',');

    $.ajax({
        type: "POST",
        url: "/providerbatchDelete",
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
    $('.providerCheckbox').prop('checked', selectAll);
}


function openYesOrNoDLG(){
	$('.zhezhao').css('display', 'block');
	$('#removeProv').fadeIn();
}

function cancleBtn(){
	$('.zhezhao').css('display', 'none');
	$('#removeProv').fadeOut();
}
function changeDLGContent(contentStr){
	var p = $(".removeMain").find("p");
	p.html(contentStr);
}
$(function(){
	$(".viewProvider").on("click",function(){
		//将被绑定的元素（a）转换成jquery对象，可以使用jquery方法
		var obj = $(this);
		window.location.href=path+"/providerview?id="+ obj.attr("proid");
	});
	
	$(".modifyProvider").on("click",function(){
		var obj = $(this);
		window.location.href=path+"/providermodify?id="+ obj.attr("proid");
	});

	$('#no').click(function () {
		cancleBtn();
	});
	
	$('#yes').click(function () {
        if(providerObj&&providerObj.ids){
            executeBatchDelete();
        }else{
		    deleteProvider(providerObj);
        }
	});

	$(".deleteProvider").on("click",function(){
		providerObj = $(this);
        changeDLGContent("你确定要删除供应商【"+providerObj.attr("proname")+"】吗？");
		openYesOrNoDLG();
	});
	
/*	$(".deleteProvider").on("click",function(){
		var obj = $(this);
		if(confirm("你确定要删除供应商【"+obj.attr("proname")+"】吗？")){
			$.ajax({
				type:"GET",
				url:path+"/jsp/provider.do",
				data:{method:"delprovider",proid:obj.attr("proid")},
				dataType:"json",
				success:function(data){
					if(data.delResult == "true"){//删除成功：移除删除行
						alert("删除成功");
						obj.parents("tr").remove();
					}else if(data.delResult == "false"){//删除失败
						alert("对不起，删除供应商【"+obj.attr("proname")+"】失败");
					}else if(data.delResult == "notexist"){
						alert("对不起，供应商【"+obj.attr("proname")+"】不存在");
					}else{
						alert("对不起，该供应商【"+obj.attr("proname")+"】下有【"+data.delResult+"】条订单，不能删除");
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
        batchDeleteProviders();
    });

    // 全选复选框事件
    $('#selectAll').on('click', function(){
        toggleSelectAll();
    });

    // 单个复选框事件
    $('.providerCheckbox').on('click', function(){
        var totalCheckboxes = $('.providerCheckbox').length;
        var checkedCheckboxes = $('.providerCheckbox:checked').length;

        $('#selectAll').prop('checked', totalCheckboxes === checkedCheckboxes);
    });
});