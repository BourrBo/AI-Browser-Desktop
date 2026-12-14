// do_tolower @ 140005ef0

/* Library Function - Multiple Matches With Same Base Name
    protected: virtual unsigned short __cdecl std::ctype<unsigned short>::do_tolower(unsigned
   short)const __ptr64
    protected: virtual wchar_t __cdecl std::ctype<wchar_t>::do_tolower(wchar_t)const __ptr64
   
   Libraries: Visual Studio 2015 Release, Visual Studio 2017 Release, Visual Studio 2019 Release */

void do_tolower(longlong param_1,wchar_t param_2)

{
  _Towlower(param_2,(_Ctypevec *)(param_1 + 0x10));
  return;
}

