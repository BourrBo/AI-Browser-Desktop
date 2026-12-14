// FUN_140025070 @ 140025070

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

_Locimp * FUN_140025070(char param_1)

{
  undefined *puVar1;
  _Locimp *p_Var2;
  undefined8 *puVar3;
  char *pcVar4;
  char *pcVar5;
  _Lockit local_res8 [8];
  
  std::_Lockit::_Lockit(local_res8,0);
  p_Var2 = DAT_140072f28;
  if (DAT_140072f28 == (_Locimp *)0x0) {
    p_Var2 = std::locale::_Locimp::_New_Locimp(false);
    FUN_140025298(p_Var2);
    *(undefined4 *)(p_Var2 + 0x20) = 0x3f;
    puVar1 = *(undefined **)(p_Var2 + 0x28);
    if (puVar1 != &DAT_14005923c) {
      if (puVar1 != (undefined *)0x0) {
        FUN_14002d0c8(puVar1);
      }
      *(undefined8 *)(p_Var2 + 0x28) = 0;
      pcVar4 = "C";
      do {
        pcVar5 = pcVar4;
        pcVar4 = pcVar5 + 1;
      } while (*pcVar4 != '\0');
      pcVar5 = pcVar5 + -0x14005923a;
      puVar3 = _malloc_base((ulonglong)pcVar5);
      *(undefined8 **)(p_Var2 + 0x28) = puVar3;
      if (puVar3 != (undefined8 *)0x0) {
        FUN_140027850(puVar3,(undefined8 *)&DAT_14005923c,(ulonglong)pcVar5);
      }
    }
    (*(code *)PTR__guard_dispatch_icall_1400553c0)(p_Var2);
    _DAT_140072ed8 = p_Var2;
    DAT_140072f08 = p_Var2;
  }
  if (param_1 != '\0') {
    (*(code *)PTR__guard_dispatch_icall_1400553c0)(p_Var2);
  }
  std::_Lockit::~_Lockit(local_res8);
  return p_Var2;
}

