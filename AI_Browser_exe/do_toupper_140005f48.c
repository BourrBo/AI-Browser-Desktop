// do_toupper @ 140005f48

/* Library Function - Multiple Matches With Same Base Name
    protected: virtual unsigned short __cdecl std::ctype<unsigned short>::do_toupper(unsigned
   short)const __ptr64
    protected: virtual wchar_t __cdecl std::ctype<wchar_t>::do_toupper(wchar_t)const __ptr64
   
   Libraries: Visual Studio 2015 Release, Visual Studio 2017 Release, Visual Studio 2019 Release */

void do_toupper(longlong param_1,wchar_t param_2)

{
  _Towupper(param_2,(_Ctypevec *)(param_1 + 0x10));
  return;
}

