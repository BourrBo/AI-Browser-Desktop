// uflow @ 1400078a4

/* Library Function - Multiple Matches With Same Base Name
    protected: virtual unsigned short __cdecl std::basic_streambuf<unsigned short,struct
   std::char_traits<unsigned short> >::uflow(void) __ptr64
    protected: virtual unsigned short __cdecl std::basic_streambuf<wchar_t,struct
   std::char_traits<wchar_t> >::uflow(void) __ptr64
   
   Library: Visual Studio 2012 Release */

undefined2 uflow(longlong *param_1)

{
  undefined2 *puVar1;
  short sVar2;
  undefined2 uVar3;
  
  sVar2 = (**(code **)(*param_1 + 0x30))();
  uVar3 = 0xffff;
  if (sVar2 != -1) {
    *(int *)param_1[10] = *(int *)param_1[10] + -1;
    puVar1 = *(undefined2 **)param_1[7];
    *(undefined2 **)param_1[7] = puVar1 + 1;
    uVar3 = *puVar1;
  }
  return uVar3;
}

