function nav(active,role){
 const roleLinks={
  ADMIN:[["dashboard","/admin.html","Dashboard"],["departments","/departments.html","Departments"],["doctors","/doctors.html","Doctors"],["patients","/patients.html","Patients"],["appointments","/appointments.html","Appointments"],["records","/medical-records.html","Records"],["payments","/payments.html","Payments"]],
  RECEPTIONIST:[["dashboard","/receptionist.html","Dashboard"],["patients","/patients.html","Patients"],["appointments","/appointments.html","Appointments"],["doctors","/doctors.html","Doctors"],["payments","/payments.html","Payments"]],
  DOCTOR:[["dashboard","/doctor.html","Dashboard"],["appointments","/appointments.html","Appointments"],["records","/medical-records.html","Records"],["patients","/patients.html","Patients"]],
  PATIENT:[["dashboard","/patient.html","Dashboard"],["appointments","/appointments.html","Appointments"],["records","/medical-records.html","Records"],["payments","/payments.html","Payments"],["doctors","/doctors.html","Doctors"]]
 };
 const links=(roleLinks[role]||roleLinks.ADMIN).map(([key,url,label])=>`<a class="${active===key?"active":""}" href="${url}"><span>${escapeHtml(label)}</span></a>`).join("");
 return `<aside class="sidebar" id="sidebar"><div class="brand"><span class="brand-mark">N</span><span>NEXUS <b style="color:var(--cyan)">CARE</b></span></div><div class="brand-sub">Smart Hospital Intelligence</div><nav class="nav">${links}</nav></aside>`;
}
function shell(title,content){
 const me=window.currentUser;
 document.body.innerHTML=`<div class="app-shell">${nav(document.body.dataset.page,me?.role)}<main class="main"><header class="topbar"><div class="topbar-left"><button type="button" class="icon-btn sidebar-toggle" id="sidebar-toggle" aria-label="Toggle navigation">☰</button><div><h1>${escapeHtml(title)}</h1><div class="breadcrumb">NEXUS CARE / Operations</div></div></div><div class="topbar-actions"><div class="user-meta"><strong>${escapeHtml(me?.username||"")}</strong><span>${escapeHtml(me?.role||"")}</span></div><button type="button" class="logout-btn" onclick="logout()" aria-label="Log out">↗</button></div></header>${content}</main></div>`;
 document.getElementById("sidebar-toggle")?.addEventListener("click",()=>document.getElementById("sidebar")?.classList.toggle("open"));
 document.querySelectorAll(".nav a").forEach(link=>link.addEventListener("click",()=>document.getElementById("sidebar")?.classList.remove("open")));
}
function toast(message){const x=document.createElement("div");x.className="toast";x.textContent=message;document.body.appendChild(x);setTimeout(()=>x.remove(),3000);}
function escapeHtml(value){return String(value??"").replace(/[&<>"']/g,c=>({"&":"&amp;","<":"&lt;",">":"&gt;",'"':"&quot;","'":"&#039;"})[c]);}
const TABLE_HTML=Symbol("trusted-table-html");
function htmlCell(markup){return {[TABLE_HTML]:String(markup)};}
function renderCell(value){return value&&typeof value==="object"&&Object.prototype.hasOwnProperty.call(value,TABLE_HTML)?value[TABLE_HTML]:escapeHtml(value);}
function table(headers,rows){return `<div class="table-wrap"><table><thead><tr>${headers.map(h=>`<th>${escapeHtml(h)}</th>`).join("")}</tr></thead><tbody>${rows.length?rows.map(r=>`<tr>${r.map(c=>`<td>${renderCell(c)}</td>`).join("")}</tr>`).join(""):`<tr><td colspan="${headers.length}" class="empty">No records found</td></tr>`}</tbody></table></div>`;}
function actionButtons(view,edit,remove){
 return `<div class="row-actions">${view?`<button type="button" class="table-btn view" data-action="view" ${view}></button>`:""}${edit?`<button type="button" class="table-btn" data-action="edit" ${edit}>Edit</button>`:""}${remove?`<button type="button" class="table-btn danger" data-action="delete" ${remove}>Delete</button>`:""}</div>`;
}
