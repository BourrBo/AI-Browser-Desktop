// ~_Fac_tidy_reg_t @ 140054abc

/* Library Function - Single Match
    public: __cdecl std::_Fac_tidy_reg_t::~_Fac_tidy_reg_t(void) __ptr64
   
   Library: Visual Studio 2019 Release */

void __thiscall std::_Fac_tidy_reg_t::~_Fac_tidy_reg_t(_Fac_tidy_reg_t *this)

{
  undefined8 *puVar1;
  longlong lVar2;
  
  while (puVar1 = DAT_140072f18, DAT_140072f18 != (undefined8 *)0x0) {
    DAT_140072f18 = (undefined8 *)*DAT_140072f18;
    lVar2 = (*(code *)PTR__guard_dispatch_icall_1400553c0)();
    if (lVar2 != 0) {
      (*(code *)PTR__guard_dispatch_icall_1400553c0)(lVar2,1);
    }
    thunk_FUN_14002d0c8(puVar1);
  }
  return;
}

