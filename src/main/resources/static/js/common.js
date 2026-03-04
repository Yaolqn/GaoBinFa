// // 更安全的 URL 参数获取
function g_getQueryString(name) {
 	const params = new URLSearchParams(window.location.search);
 	return params.get(name);
 }

// 密码 salt（修正拼写）
var g_password_salt = "1a2b3c4d";

// // 封装 loading
 var g_loading = {
 	show: function() {
 		this.idx = layer.msg('处理中...', {
 			icon: 16,
 			shade: [0.5, '#f5f5f5'],
 			scrollbar: false,
 			time: 100000
 		});
 	},
 	hide: function() {
 		if (this.idx) layer.close(this.idx);
 	}
 };

// 独立的时间格式化函数（避免污染原型）
function formatDate(date, fmt) {
	if (!date) return '';
	date = new Date(date);
	const o = {
		'M+': date.getMonth() + 1,
		'd+': date.getDate(),
		'H+': date.getHours(),
		'm+': date.getMinutes(),
		's+': date.getSeconds()
	};
	if (/(y+)/.test(fmt)) {
		fmt = fmt.replace(RegExp.$1, (date.getFullYear() + '').substr(4 - RegExp.$1.length));
	}
	for (let k in o) {
		if (new RegExp('(' + k + ')').test(fmt)) {
			const str = o[k] + '';
			fmt = fmt.replace(RegExp.$1, RegExp.$1.length === 1 ? str : ('00' + str).substr(str.length));
		}
	}
	return fmt;
}


// //使用示例
// formatDate(new Date(), 'yyyy-MM-dd HH:mm:ss')
// //展示loading
// function g_showLoading(){
// 	var idx = layer.msg('处理中...', {icon: 16,shade: [0.5, '#f5f5f5'],scrollbar: false,offset: '0px', time:100000}) ;
// 	return idx;
// }
// //salt
// var g_password_salt="1a2b3c4d"
// // 获取url参数
// function g_getQueryString(name) {
// 	var reg = new RegExp("(^|&)" + name + "=([^&]*)(&|$)");
// 	var r = window.location.search.substr(1).match(reg);
// 	if(r != null) return unescape(r[2]);
// 	return null;
// };
// //设定时间格式化函数，使用new Date().format("yyyy-MM-dd HH:mm:ss");
//  Date.prototype.format = function (format) {
//  	var args = {
//  		"M+": this.getMonth() + 1,
// 		"d+": this.getDate(),
//  		"H+": this.getHours(),
//  		"m+": this.getMinutes(),
//  		"s+": this.getSeconds(),
//  	};
//  	if (/(y+)/.test(format))
//  		format = format.replace(RegExp.$1, (this.getFullYear() + "").substr(4 - RegExp.$1.length));
//  	for (var i in args) {
//  		var n = args[i];
//  		if (new RegExp("(" + i + ")").test(format))
//  			format = format.replace(RegExp.$1, RegExp.$1.length == 1 ? n : ("00" + n).substr(("" + n).length));
//  	}
//  	return format;
//  };
