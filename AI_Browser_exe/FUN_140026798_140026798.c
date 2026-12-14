// FUN_140026798 @ 140026798

void FUN_140026798(ulonglong param_1)

{
  bool bVar1;
  undefined7 extraout_var;
  LPVOID pvVar2;
  
  do {
    pvVar2 = _malloc_base(param_1);
    if (pvVar2 != (LPVOID)0x0) {
      return;
    }
    bVar1 = FUN_14003c754(param_1);
  } while ((int)CONCAT71(extraout_var,bVar1) != 0);
  if (param_1 == 0xffffffffffffffff) {
                    /* WARNING: Subroutine does not return */
    FUN_140004bc4();
  }
                    /* WARNING: Subroutine does not return */
  FUN_140024e20();
}

