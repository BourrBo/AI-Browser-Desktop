// FUN_140008504 @ 140008504

undefined8 * FUN_140008504(char *param_1)

{
  ulonglong uVar1;
  size_t sVar2;
  undefined8 *puVar3;
  
  sVar2 = strlen(param_1);
  uVar1 = sVar2 + 1;
  puVar3 = _calloc_base(uVar1,1);
  if (puVar3 != (undefined8 *)0x0) {
    if (uVar1 != 0) {
      FUN_140027850(puVar3,(undefined8 *)param_1,uVar1);
    }
    return puVar3;
  }
                    /* WARNING: Subroutine does not return */
  FUN_140024e20();
}

