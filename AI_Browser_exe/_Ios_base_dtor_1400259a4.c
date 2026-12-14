// _Ios_base_dtor @ 1400259a4

/* Library Function - Single Match
    private: static void __cdecl std::ios_base::_Ios_base_dtor(class std::ios_base * __ptr64)
   
   Library: Visual Studio 2019 Release */

void __cdecl std::ios_base::_Ios_base_dtor(ios_base *param_1)

{
  LPVOID pvVar1;
  longlong lVar2;
  
  lVar2 = *(longlong *)(param_1 + 8);
  if ((lVar2 == 0) ||
     ((&DAT_140072fa0)[lVar2] = (&DAT_140072fa0)[lVar2] + -1, (char)(&DAT_140072fa0)[lVar2] < '\x01'
     )) {
    _Tidy(param_1);
    pvVar1 = *(LPVOID *)(param_1 + 0x40);
    if (pvVar1 != (LPVOID)0x0) {
      if (*(longlong *)((longlong)pvVar1 + 8) != 0) {
        lVar2 = (*(code *)PTR__guard_dispatch_icall_1400553c0)();
        if (lVar2 != 0) {
          (*(code *)PTR__guard_dispatch_icall_1400553c0)(lVar2,1);
        }
      }
      thunk_FUN_14002d0c8(pvVar1);
    }
  }
  return;
}

