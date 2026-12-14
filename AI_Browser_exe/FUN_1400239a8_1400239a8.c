// FUN_1400239a8 @ 1400239a8

/* WARNING: Function: __security_check_cookie replaced with injection: security_check_cookie */
/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

undefined1 FUN_1400239a8(void)

{
  ulonglong uVar1;
  undefined8 *puVar2;
  ulonglong uVar3;
  undefined8 **ppuVar4;
  LPVOID pvVar5;
  undefined8 *puVar6;
  short *psVar7;
  undefined1 uVar8;
  undefined1 auStack_98 [32];
  undefined8 **local_78;
  undefined8 uStack_70;
  undefined8 local_68;
  ulonglong uStack_60;
  LPVOID local_58;
  undefined8 uStack_50;
  undefined8 local_48;
  ulonglong uStack_40;
  longlong local_38 [4];
  ulonglong local_18;
  
  local_18 = DAT_140071348 ^ (ulonglong)auStack_98;
  local_58 = (LPVOID)0x0;
  uStack_50 = 0;
  local_48 = 0;
  uStack_40 = 0;
  uVar1 = FUN_14002d22c((undefined1 (*) [32])L"JPACKAGE_DEBUG");
  FUN_140001934(&local_58,(undefined8 *)L"JPACKAGE_DEBUG",uVar1);
  uStack_70 = 0;
  local_68 = _DAT_140055c10;
  uStack_60 = _UNK_140055c18;
  local_78 = (undefined8 **)0x0;
  puVar2 = FUN_140022dd4(local_38,&DAT_140059248,(LPCWSTR)&local_58,&local_78);
  psVar7 = &DAT_1400560e0;
  uVar1 = FUN_14002d22c((undefined1 (*) [32])&DAT_1400560e0);
  puVar6 = puVar2;
  if (7 < (ulonglong)puVar2[3]) {
    puVar6 = (undefined8 *)*puVar2;
  }
  uVar3 = puVar2[2];
  if (uVar3 == uVar1) {
    uVar8 = 1;
    if (uVar3 != 0) {
      do {
        if (*(short *)((longlong)(puVar6 + -0x2800ac1c) + (longlong)psVar7) != *psVar7)
        goto LAB_140023a7b;
        psVar7 = psVar7 + 1;
        uVar3 = uVar3 - 1;
      } while (uVar3 != 0);
    }
  }
  else {
LAB_140023a7b:
    uVar8 = 0;
  }
  FID_conflict__Tidy_deallocate(local_38);
  if (7 < uStack_60) {
    ppuVar4 = local_78;
    if ((0xfff < uStack_60 * 2 + 2) &&
       (ppuVar4 = (undefined8 **)local_78[-1],
       0x1f < (ulonglong)((longlong)local_78 + (-8 - (longlong)ppuVar4)))) {
                    /* WARNING: Subroutine does not return */
      FUN_14002d050();
    }
    thunk_FUN_14002d0c8(ppuVar4);
  }
  local_68 = _DAT_140055c10;
  uStack_60 = _UNK_140055c18;
  local_78 = (undefined8 **)((ulonglong)local_78 & 0xffffffffffff0000);
  if (7 < uStack_40) {
    pvVar5 = local_58;
    if ((0xfff < uStack_40 * 2 + 2) &&
       (pvVar5 = *(LPVOID *)((longlong)local_58 + -8),
       0x1f < (ulonglong)((longlong)local_58 + (-8 - (longlong)pvVar5)))) {
                    /* WARNING: Subroutine does not return */
      FUN_14002d050();
    }
    thunk_FUN_14002d0c8(pvVar5);
  }
  return uVar8;
}

