// do_narrow @ 140005da4

/* WARNING: Function: __security_check_cookie replaced with injection: security_check_cookie */
/* Library Function - Multiple Matches With Same Base Name
    protected: virtual unsigned short const * __ptr64 __cdecl std::ctype<unsigned
   short>::do_narrow(unsigned short const * __ptr64,unsigned short const * __ptr64,char,char *
   __ptr64)const __ptr64
    protected: virtual wchar_t const * __ptr64 __cdecl std::ctype<wchar_t>::do_narrow(wchar_t const
   * __ptr64,wchar_t const * __ptr64,char,char * __ptr64)const __ptr64
   
   Library: Visual Studio 2019 Release */

wchar_t * do_narrow(longlong param_1,wchar_t *param_2,wchar_t *param_3,char param_4,char *param_5)

{
  int iVar1;
  char cVar2;
  undefined1 auStack_58 [32];
  mbstate_t local_38 [2];
  char local_30 [8];
  ulonglong local_28;
  
  local_28 = DAT_140071348 ^ (ulonglong)auStack_58;
  if (param_2 != param_3) {
    do {
      local_38[0] = 0;
      local_38[1] = 0;
      iVar1 = _Wcrtomb(local_30,*param_2,local_38,(_Cvtvec *)(param_1 + 0x30));
      cVar2 = local_30[0];
      if (iVar1 != 1) {
        cVar2 = param_4;
      }
      param_2 = param_2 + 1;
      *param_5 = cVar2;
      param_5 = param_5 + 1;
    } while (param_2 != param_3);
  }
  return param_2;
}

