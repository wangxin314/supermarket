var userObj;

//用户管理页面上点击删除按钮弹出删除框(userlist.jsp)
function deleteUser(obj){
	$.ajax({
		type:"GET",
        url:"/userdelete",
        data:{id:obj.attr("userid")},
		dataType:"json",
		success:function(data){
			if(data.delResult == "true"){//删除成功：移除删除行
				cancleBtn();
                alert(data.message);
                location.reload();
				obj.parents("tr").remove();
			}else if(data.delResult == "false"){//删除失败
				//alert("对不起，删除用户【"+obj.attr("username")+"】失败");
				changeDLGContent("对不起，删除用户【"+obj.attr("username")+"】失败");
			}else if(data.delResult == "notexist"){
				//alert("对不起，用户【"+obj.attr("username")+"】不存在");
				changeDLGContent("对不起，用户【"+obj.attr("username")+"】不存在");
			}
		},
		error:function(data){
			//alert("对不起，删除失败");
			changeDLGContent("对不起，删除失败");
		}
	});
}

// 批量删除函数
function batchDeleteUsers(){
    // 获取所有选中的复选框
    var checkedBoxes = $('.userCheckbox:checked');

    if (checkedBoxes.length === 0) {
        changeDLGContent("请选择要删除的用户");
        openYesOrNoDLG();
        return;
    }

    // 收集选中的用户ID
    var ids = [];
    var usernames = [];

    checkedBoxes.each(function(){
        var checkbox = $(this);
        var row = checkbox.closest('tr');
        ids.push(checkbox.val());
        usernames.push(row.find('td').eq(2).text().trim()); // 用户名在第三列（索引2）
    });

    userObj = {
        ids: ids,
        usernames: usernames
    };

    var message = "你确定要删除以下用户吗？<br>";
    usernames.forEach(function(username){
        message += "【" + username + "】<br>";
    });
    changeDLGContent(message);
    openYesOrNoDLG();
}

// 执行批量删除
function executeBatchDelete(){
    var ids = userObj.ids.join(',');

    $.ajax({
        type: "POST",
        url: "/batchDelete",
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
    $('.userCheckbox').prop('checked', selectAll);
}


function openYesOrNoDLG(){
	$('.zhezhao').css('display', 'block');
	$('#removeUse').fadeIn();
}

function cancleBtn(){
	$('.zhezhao').css('display', 'none');
	$('#removeUse').fadeOut();
}
function changeDLGContent(contentStr){
	var p = $(".removeMain").find("p");
	p.html(contentStr);
}

$(function(){
	//通过jquery的class选择器（数组）
	//对每个class为viewUser的元素进行动作绑定（click）
	/**
	 * bind、live、delegate
	 * on
	 */
	$(".viewUser").on("click",function(){
		//将被绑定的元素（a）转换成jquery对象，可以使用jquery方法
		var obj = $(this);
		window.location.href=path+"/userview?id="+ obj.attr("userid");
	});
	
	$(".modifyUser").on("click",function(){
		var obj = $(this);
		window.location.href=path+"/usermodify?id="+ obj.attr("userid");
	});

	$('#no').click(function () {
		cancleBtn();
	});
	
	$('#yes').click(function () {
        if (userObj && userObj.ids) {
            // 批量删除
            executeBatchDelete();
        } else {
            // 单删除
            deleteUser(userObj);
        }
	});

	$(".deleteUser").on("click",function(){
		userObj = $(this);
		changeDLGContent("你确定要删除用户【"+userObj.attr("username")+"】吗？");
		openYesOrNoDLG();
	});
	
	/*$(".deleteUser").on("click",function(){
		var obj = $(this);
		if(confirm("你确定要删除用户【"+obj.attr("username")+"】吗？")){
			$.ajax({
				type:"GET",
				url:path+"/jsp/user.do",
				data:{method:"deluser",uid:obj.attr("userid")},
				dataType:"json",
				success:function(data){
					if(data.delResult == "true"){//删除成功：移除删除行
						alert("删除成功");
						obj.parents("tr").remove();
					}else if(data.delResult == "false"){//删除失败
						alert("对不起，删除用户【"+obj.attr("username")+"】失败");
					}else if(data.delResult == "notexist"){
						alert("对不起，用户【"+obj.attr("username")+"】不存在");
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
        batchDeleteUsers();
    });

    // 全选复选框事件
    $('#selectAll').on('click', function(){
        toggleSelectAll();
    });

    // 单个复选框事件
    $('.userCheckbox').on('click', function(){
        var totalCheckboxes = $('.userCheckbox').length;
        var checkedCheckboxes = $('.userCheckbox:checked').length;

        $('#selectAll').prop('checked', totalCheckboxes === checkedCheckboxes);
    });
});
