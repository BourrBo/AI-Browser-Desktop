// do_widen @ 140005fa0

/* Library Function - Multiple Matches With Same Base Name
    protected: virtual unsigned short __cdecl std::ctype<unsigned short>::do_widen(char)const
   __ptr64
    protected: virtual wchar_t __cdecl std::ctype<wchar_t>::do_widen(char)const __ptr64
   
   Libraries: Visual Studio 2017 Release, Visual Studio 2019 Release */

wchar_t do_widen(longlong param_1,char param_2)

{
  int iVar1;
  wchar_t local_res8 [4];
  char local_res10 [8];
  mbstate_t local_res18 [4];
  
  local_res18[0] = 0;
  local_res18[1] = 0;
  local_res10[0] = param_2;
  iVar1 = _Mbrtowc(local_res8,local_res10,1,local_res18,(_Cvtvec *)(param_1 + 0x30));
  if (iVar1 < 0) {
    local_res8[0] = L'\xffff';
  }
  return local_res8[0];
}

