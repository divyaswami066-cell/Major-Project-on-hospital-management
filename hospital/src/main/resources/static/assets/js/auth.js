async function requireRole(roles=[]){
 try{
  const me=await Api.get("/api/auth/me");
  if(roles.length&&!roles.includes(me.role)){ const pages={ADMIN:"/admin.html",RECEPTIONIST:"/receptionist.html",DOCTOR:"/doctor.html",PATIENT:"/patient.html"};window.location.replace(pages[me.role]||"/login.html");return null;}
  window.currentUser=me;
  const name=document.querySelector("[data-username]");
  if(name) name.textContent=me.username;
  return me;
 }catch(e){ window.location.href="/login.html"; return null; }
}
async function logout(){try{await Api.post("/api/auth/logout",{})}catch(e){}finally{window.location.href="/login.html";}}
