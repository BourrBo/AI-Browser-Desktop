// do_is @ 140005d10

/* Library Function - Multiple Matches With Same Base Name
    protected: virtual unsigned short const * __ptr64 __cdecl std::ctype<unsigned
   short>::do_is(unsigned short const * __ptr64,unsigned short const * __ptr64,short * __ptr64)const
   __ptr64
    protected: virtual wchar_t const * __ptr64 __cdecl std::ctype<wchar_t>::do_is(wchar_t const *
   __ptr64,wchar_t const * __ptr64,short * __ptr64)const __ptr64
   
   Libraries: Visual Studio 2015 Release, Visual Studio 2017 Release, Visual Studio 2019 Release */

void do_is(longlong param_1,wchar_t *param_2,wchar_t *param_3,short *param_4)

{
  _Getwctypes(param_2,param_3,param_4,(_Ctypevec *)(param_1 + 0x10));
  return;
}

