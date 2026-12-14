// failure @ 140003640

/* Library Function - Single Match
    public: __cdecl std::ios_base::failure::failure(char const * __ptr64,class std::error_code const
   & __ptr64) __ptr64
   
   Libraries: Visual Studio 2015 Release, Visual Studio 2017 Release, Visual Studio 2019 Release */

failure * __thiscall
std::ios_base::failure::failure(failure *this,char *param_1,error_code *param_2)

{
  undefined8 local_18;
  undefined8 uStack_10;
  
  local_18 = *(undefined8 *)param_2;
  uStack_10 = *(undefined8 *)(param_2 + 8);
  FUN_14000378c((undefined8 *)this,&local_18,param_1);
  *(undefined ***)this = vftable;
  return this;
}

