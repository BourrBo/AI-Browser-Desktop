// _Locimp_dtor @ 140025164

/* Library Function - Single Match
    private: static void __cdecl std::locale::_Locimp::_Locimp_dtor(class std::locale::_Locimp *
   __ptr64)
   
   Library: Visual Studio 2019 Release */

void __cdecl std::locale::_Locimp::_Locimp_dtor(_Locimp *param_1)

{
  longlong lVar1;
  longlong lVar2;
  _Lockit local_res8 [8];
  
  _Lockit::_Lockit(local_res8,0);
  lVar2 = *(longlong *)(param_1 + 0x18);
  while (lVar2 != 0) {
    lVar2 = lVar2 + -1;
    if (*(longlong *)(*(longlong *)(param_1 + 0x10) + lVar2 * 8) != 0) {
      lVar1 = (*(code *)PTR__guard_dispatch_icall_1400553c0)();
      if (lVar1 != 0) {
        (*(code *)PTR__guard_dispatch_icall_1400553c0)(lVar1,1);
      }
    }
  }
  FUN_14002d0c8(*(LPVOID *)(param_1 + 0x10));
  _Lockit::~_Lockit(local_res8);
  return;
}

