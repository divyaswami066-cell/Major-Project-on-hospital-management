window.Api={
 async request(path,options={}){
  const config={credentials:"include",headers:{Accept:"application/json"},...options};
  config.headers={...config.headers,...(options.headers||{})};
  if(options.body!=null && !(options.body instanceof FormData) && typeof options.body==="object"){
   config.body=JSON.stringify(options.body);config.headers["Content-Type"]="application/json";
  }
  let response;
  try{response=await fetch(path,config)}catch(error){throw new Error("Cannot reach the server. Please check that NEXUS CARE is running.");}
  const text=await response.text();let data=null;
  if(text){try{data=JSON.parse(text)}catch{data=text}}
  if(response.status===401){throw new ApiError("Your session has expired. Please sign in again.",401);}
  if(response.status===403){throw new ApiError(data?.message||"You do not have permission to perform this action.",403);}
  if(!response.ok){throw new ApiError(data?.message||`Request failed (${response.status})`,response.status,data);}
  return data;
 },
 get(path){return this.request(path,{method:"GET"})},
 post(path,body){return this.request(path,{method:"POST",body})},
 put(path,body){return this.request(path,{method:"PUT",body})},
 delete(path){return this.request(path,{method:"DELETE"})}
};
class ApiError extends Error{constructor(message,status,data){super(message);this.status=status;this.data=data}}
