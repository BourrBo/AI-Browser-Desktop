// do_is @ 140005d2c

/* Library Function - Multiple Matches With Same Base Name
    protected: virtual bool __cdecl std::ctype<unsigned short>::do_is(short,unsigned short)const
   __ptr64
    protected: virtual bool __cdecl std::ctype<wchar_t>::do_is(short,wchar_t)const __ptr64
   
   Libraries: Visual Studio 2017 Release, Visual Studio 2019 Release */

bool do_is(longlong param_1,ushort param_2,wchar_t param_3)

{
  ushort uVar1;
  
  uVar1 = _Getwctype(param_3,(_Ctypevec *)(param_1 + 0x10));
  return (param_2 & uVar1) != 0;
}

