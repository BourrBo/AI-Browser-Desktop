// do_toupper @ 140005f58

/* Library Function - Multiple Matches With Same Base Name
    protected: virtual unsigned short const * __ptr64 __cdecl std::ctype<unsigned
   short>::do_toupper(unsigned short * __ptr64,unsigned short const * __ptr64)const __ptr64
    protected: virtual wchar_t const * __ptr64 __cdecl std::ctype<wchar_t>::do_toupper(wchar_t *
   __ptr64,wchar_t const * __ptr64)const __ptr64
   
   Library: Visual Studio 2019 Release */

wchar_t * do_toupper(longlong param_1,wchar_t *param_2,wchar_t *param_3)

{
  wchar_t wVar1;
  
  if (param_2 != param_3) {
    do {
      wVar1 = _Towupper(*param_2,(_Ctypevec *)(param_1 + 0x10));
      *param_2 = wVar1;
      param_2 = param_2 + 1;
    } while (param_2 != param_3);
  }
  return param_2;
}

