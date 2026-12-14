// FUN_140034084 @ 140034084

ulonglong FUN_140034084(FILE *param_1)

{
  bool bVar1;
  uint uVar2;
  ulong *puVar3;
  ulonglong uVar4;
  undefined *puVar5;
  undefined *puVar6;
  undefined1 auStack_38 [32];
  undefined1 *local_18;
  
  local_18 = auStack_38;
  if (param_1 == (FILE *)0x0) {
    local_18 = auStack_38;
    puVar3 = __doserrno();
    *puVar3 = 0x16;
    FUN_14002d030();
    return 0xffffffff;
  }
  FUN_1400339e4((longlong)param_1);
  bVar1 = true;
  if ((*(uint *)((longlong)&param_1->_base + 4) >> 0xc & 1) == 0) {
    uVar2 = _fileno(param_1);
    if (uVar2 < 0xfffffffe) {
      puVar6 = (undefined *)
               ((&DAT_140074170)[(longlong)(int)uVar2 >> 6] + (ulonglong)(uVar2 & 0x3f) * 0x48);
    }
    else {
      puVar6 = &DAT_140071720;
    }
    puVar5 = &DAT_140071720;
    if (puVar6[0x39] == '\0') {
      if (uVar2 < 0xfffffffe) {
        puVar5 = (undefined *)
                 ((&DAT_140074170)[(longlong)(int)uVar2 >> 6] + (ulonglong)(uVar2 & 0x3f) * 0x48);
      }
      if ((puVar5[0x3d] & 1) == 0) goto LAB_140034150;
    }
    bVar1 = false;
  }
LAB_140034150:
  if (bVar1) {
    uVar4 = _fgetc_nolock(param_1);
    uVar4 = uVar4 & 0xffffffff;
    FUN_1400339f0((longlong)param_1);
  }
  else {
    puVar3 = __doserrno();
    *puVar3 = 0x16;
    FUN_14002d030();
    FUN_14002cc18(local_18,(PVOID)0x140034177);
    uVar4 = 0xffffffff;
  }
  return uVar4;
}

