// FUN_140006ccc @ 140006ccc

/* WARNING: Function: __security_check_cookie replaced with injection: security_check_cookie */
/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

bool FUN_140006ccc(longlong param_1)

{
  LPVOID *ppvVar1;
  ushort *puVar2;
  undefined8 **ppuVar3;
  longlong *plVar4;
  LPVOID pvVar5;
  ushort *puVar6;
  longlong lVar7;
  longlong *plVar8;
  longlong lVar9;
  bool bVar10;
  undefined1 auStack_c8 [32];
  longlong *local_a8;
  longlong *plStack_a0;
  longlong local_98;
  undefined8 **local_88;
  undefined8 uStack_80;
  undefined8 local_78;
  ulonglong uStack_70;
  LPVOID local_68 [3];
  ulonglong local_50;
  ushort local_48 [16];
  ulonglong local_28;
  
  local_28 = DAT_140071348 ^ (ulonglong)auStack_c8;
  uStack_80 = 0;
  local_78 = _DAT_140055c10;
  uStack_70 = _UNK_140055c18;
  local_88 = (undefined8 **)0x0;
  FUN_140022dd4(local_68,&DAT_140059248,(LPCWSTR)(param_1 + 0x78),&local_88);
  if (7 < uStack_70) {
    ppuVar3 = local_88;
    if ((0xfff < uStack_70 * 2 + 2) &&
       (ppuVar3 = (undefined8 **)local_88[-1],
       0x1f < (ulonglong)((longlong)local_88 + (-8 - (longlong)ppuVar3)))) {
                    /* WARNING: Subroutine does not return */
      FUN_14002d050();
    }
    thunk_FUN_14002d0c8(ppuVar3);
  }
  local_78 = _DAT_140055c10;
  uStack_70 = _UNK_140055c18;
  local_88 = (undefined8 **)((ulonglong)local_88 & 0xffffffffffff0000);
  ppvVar1 = (LPVOID *)FUN_1400247c8(local_48,local_68);
  if (local_68 != ppvVar1) {
    FID_conflict__Tidy_deallocate((longlong *)local_68);
    FUN_140027850(local_68,ppvVar1,0x20);
    ppvVar1[2] = (LPVOID)0x0;
    ppvVar1[3] = (LPVOID)0x7;
    *(ushort *)ppvVar1 = 0;
  }
  FID_conflict__Tidy_deallocate((longlong *)local_48);
  uStack_80 = 0;
  local_78 = _DAT_140055c20;
  uStack_70 = _UNK_140055c28;
  local_88 = (undefined8 **)(ulonglong)DAT_14005682c;
  FUN_14000778c((longlong *)&local_a8,local_68,(short *)&local_88,0);
  if (7 < uStack_70) {
    ppuVar3 = local_88;
    if ((0xfff < uStack_70 * 2 + 2) &&
       (ppuVar3 = (undefined8 **)local_88[-1],
       0x1f < (ulonglong)((longlong)local_88 + (-8 - (longlong)ppuVar3)))) {
                    /* WARNING: Subroutine does not return */
      FUN_14002d050();
    }
    thunk_FUN_14002d0c8(ppuVar3);
  }
  local_78 = _DAT_140055c10;
  uStack_70 = _UNK_140055c18;
  local_88 = (undefined8 **)((ulonglong)local_88 & 0xffffffffffff0000);
  puVar2 = FUN_1400247c8(local_48,(undefined8 *)(param_1 + 0x58));
  for (plVar4 = local_a8; plVar4 != plStack_a0; plVar4 = plVar4 + 4) {
    puVar6 = puVar2;
    if (7 < *(ulonglong *)(puVar2 + 0xc)) {
      puVar6 = *(ushort **)puVar2;
    }
    plVar8 = plVar4;
    if (7 < (ulonglong)plVar4[3]) {
      plVar8 = (longlong *)*plVar4;
    }
    lVar7 = plVar4[2];
    if (lVar7 == *(longlong *)(puVar2 + 8)) {
      if (lVar7 == 0) break;
      lVar9 = (longlong)plVar8 - (longlong)puVar6;
      while (*(ushort *)((longlong)puVar6 + lVar9) == *puVar6) {
        puVar6 = puVar6 + 1;
        lVar7 = lVar7 + -1;
        if (lVar7 == 0) goto LAB_140006ebe;
      }
    }
  }
LAB_140006ebe:
  bVar10 = plStack_a0 != plVar4;
  FID_conflict__Tidy_deallocate((longlong *)local_48);
  plVar4 = local_a8;
  if (local_a8 != (longlong *)0x0) {
    for (; plVar4 != plStack_a0; plVar4 = plVar4 + 4) {
      FID_conflict__Tidy_deallocate(plVar4);
    }
    plVar4 = local_a8;
    if ((0xfff < (local_98 - (longlong)local_a8 & 0xffffffffffffffe0U)) &&
       (plVar4 = (longlong *)local_a8[-1],
       0x1f < (ulonglong)((longlong)local_a8 + (-8 - (longlong)plVar4)))) {
                    /* WARNING: Subroutine does not return */
      FUN_14002d050();
    }
    thunk_FUN_14002d0c8(plVar4);
    local_a8 = (longlong *)0x0;
    plStack_a0 = (longlong *)0x0;
    local_98 = 0;
  }
  if (7 < local_50) {
    pvVar5 = local_68[0];
    if ((0xfff < local_50 * 2 + 2) &&
       (pvVar5 = *(LPVOID *)((longlong)local_68[0] + -8),
       0x1f < (ulonglong)((longlong)local_68[0] + (-8 - (longlong)pvVar5)))) {
                    /* WARNING: Subroutine does not return */
      FUN_14002d050();
    }
    thunk_FUN_14002d0c8(pvVar5);
  }
  return bVar10;
}

