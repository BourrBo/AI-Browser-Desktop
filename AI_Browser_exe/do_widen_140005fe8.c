// do_widen @ 140005fe8

/* Library Function - Single Match
    protected: virtual char const * __ptr64 __cdecl std::ctype<wchar_t>::do_widen(char const *
   __ptr64,char const * __ptr64,wchar_t * __ptr64)const __ptr64
   
   Library: Visual Studio 2019 Release */

char * __thiscall
std::ctype<wchar_t>::do_widen(ctype<wchar_t> *this,char *param_1,char *param_2,wchar_t *param_3)

{
  int iVar1;
  wchar_t wVar2;
  char local_res10 [8];
  wchar_t local_res18 [8];
  mbstate_t local_28 [4];
  
  if (param_1 != param_2) {
    do {
      local_res10[0] = *param_1;
      local_28[0] = 0;
      local_28[1] = 0;
      iVar1 = _Mbrtowc(local_res18,local_res10,1,local_28,(_Cvtvec *)(this + 0x30));
      wVar2 = local_res18[0];
      if (iVar1 < 0) {
        wVar2 = L'\xffff';
      }
      param_1 = param_1 + 1;
      *param_3 = wVar2;
      param_3 = param_3 + 1;
    } while (param_1 != param_2);
  }
  return param_1;
}

