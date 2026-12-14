// FUN_140018e8c @ 140018e8c

/* WARNING: Function: __security_check_cookie replaced with injection: security_check_cookie */
/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

undefined8 * FUN_140018e8c(undefined8 *param_1,ushort *param_2)

{
  bool bVar1;
  bool bVar2;
  ulonglong uVar3;
  ulonglong uVar4;
  longlong lVar5;
  ushort *puVar6;
  ushort *****pppppuVar7;
  ushort ****ppppuVar8;
  undefined1 auStackY_c8 [32];
  ushort ****local_88;
  undefined8 uStack_80;
  longlong local_78;
  ulonglong uStack_70;
  ushort ***local_68;
  undefined8 uStack_60;
  longlong local_58;
  ulonglong uStack_50;
  ulonglong local_48;
  
  local_48 = DAT_140071348 ^ (ulonglong)auStackY_c8;
  local_68 = (ushort ***)0x0;
  uStack_60 = 0;
  local_58 = 0;
  uStack_50 = 0;
  uVar3 = FUN_14002d22c((undefined1 (*) [32])&DAT_140056838);
  FUN_140001934(&local_68,(undefined8 *)&DAT_140056838,uVar3);
  bVar2 = false;
  uVar3 = FUN_140023f44((undefined8 *)param_2,(short *)&local_68,0);
  if ((char)uVar3 == '\0') {
    local_88 = (ushort ****)0x0;
    uStack_80 = 0;
    local_78 = 0;
    uStack_70 = 0;
    uVar3 = FUN_14002d22c((undefined1 (*) [32])&DAT_140056840);
    FUN_140001934(&local_88,(undefined8 *)&DAT_140056840,uVar3);
    bVar2 = true;
    uVar3 = FUN_140023f44((undefined8 *)param_2,(short *)&local_88,0);
    bVar1 = false;
    if ((char)uVar3 != '\0') goto LAB_140018f5c;
  }
  else {
LAB_140018f5c:
    bVar1 = true;
  }
  if (bVar2) {
    if (7 < uStack_70) {
      pppppuVar7 = (ushort *****)local_88;
      if ((0xfff < uStack_70 * 2 + 2) &&
         (pppppuVar7 = (ushort *****)local_88[-1],
         0x1f < (ulonglong)((longlong)local_88 + (-8 - (longlong)pppppuVar7)))) {
                    /* WARNING: Subroutine does not return */
        FUN_14002d050();
      }
      thunk_FUN_14002d0c8(pppppuVar7);
    }
    local_78 = _DAT_140055c10;
    uStack_70 = _UNK_140055c18;
    local_88 = (ushort ****)((ulonglong)local_88 & 0xffffffffffff0000);
  }
  if (7 < uStack_50) {
    ppppuVar8 = (ushort ****)local_68;
    if ((0xfff < uStack_50 * 2 + 2) &&
       (ppppuVar8 = (ushort ****)local_68[-1],
       0x1f < (ulonglong)((longlong)local_68 + (-8 - (longlong)ppppuVar8)))) {
                    /* WARNING: Subroutine does not return */
      FUN_14002d050();
    }
    thunk_FUN_14002d0c8(ppppuVar8);
  }
  if (bVar1) {
    uVar3 = *(ulonglong *)(param_2 + 8);
    local_88 = (ushort ****)0x0;
    uStack_80 = 0;
    local_78 = 0;
    uStack_70 = 0;
    uVar4 = uVar3 - 2;
    if (uVar3 < uVar3 - 2) {
      uVar4 = uVar3;
    }
    puVar6 = param_2;
    if (7 < *(ulonglong *)(param_2 + 0xc)) {
      puVar6 = *(ushort **)param_2;
    }
    FUN_140001934(&local_88,(undefined8 *)puVar6,uVar4);
    uVar3 = FUN_14002d22c((undefined1 (*) [32])&DAT_140056848);
    uVar4 = uStack_70;
    ppppuVar8 = local_88;
    pppppuVar7 = &local_88;
    if (7 < uStack_70) {
      pppppuVar7 = (ushort *****)local_88;
    }
    uVar3 = FUN_140018910((ushort *)pppppuVar7,local_78,0xffffffffffffffff,(ushort *)&DAT_140056848,
                          uVar3);
    if (7 < uVar4) {
      pppppuVar7 = (ushort *****)ppppuVar8;
      if ((0xfff < uVar4 * 2 + 2) &&
         (pppppuVar7 = (ushort *****)ppppuVar8[-1],
         0x1f < (ulonglong)((longlong)ppppuVar8 + (-8 - (longlong)pppppuVar7)))) {
                    /* WARNING: Subroutine does not return */
        FUN_14002d050();
      }
      thunk_FUN_14002d0c8(pppppuVar7);
    }
  }
  else {
    uVar3 = FUN_14002d22c((undefined1 (*) [32])&DAT_140056848);
    puVar6 = param_2;
    if (7 < *(ulonglong *)(param_2 + 0xc)) {
      puVar6 = *(ushort **)param_2;
    }
    uVar3 = FUN_140018910(puVar6,*(longlong *)(param_2 + 8),0xffffffffffffffff,
                          (ushort *)&DAT_140056848,uVar3);
  }
  if (uVar3 != 0xffffffffffffffff) {
    uVar4 = FUN_14002d22c((undefined1 (*) [32])&DAT_140056848);
    puVar6 = param_2;
    if (7 < *(ulonglong *)(param_2 + 0xc)) {
      puVar6 = *(ushort **)param_2;
    }
    lVar5 = FUN_1400187dc(puVar6,*(longlong *)(param_2 + 8),uVar3,(ushort *)&DAT_140056848,uVar4);
    if (lVar5 != -1) {
      local_88 = (ushort ****)0x0;
      uStack_80 = 0;
      local_78 = 0;
      uStack_70 = 0;
      uVar3 = lVar5 + 1U;
      if (*(ulonglong *)(param_2 + 8) < lVar5 + 1U) {
        uVar3 = *(ulonglong *)(param_2 + 8);
      }
      if (7 < *(ulonglong *)(param_2 + 0xc)) {
        param_2 = *(ushort **)param_2;
      }
      FUN_140001934(&local_88,(undefined8 *)param_2,uVar3);
      pppppuVar7 = &local_88;
      bVar1 = false;
      bVar2 = true;
      goto LAB_140019191;
    }
  }
  uStack_60 = 0;
  local_58 = _DAT_140055c10;
  uStack_50 = _UNK_140055c18;
  local_68 = (ushort ***)0x0;
  pppppuVar7 = (ushort *****)&local_68;
  bVar1 = true;
  bVar2 = false;
LAB_140019191:
  *param_1 = 0;
  param_1[1] = 0;
  param_1[2] = 0;
  param_1[3] = 0;
  FUN_140027850(param_1,pppppuVar7,0x20);
  pppppuVar7[2] = (ushort ****)0x0;
  pppppuVar7[3] = (ushort ****)0x7;
  *(undefined2 *)pppppuVar7 = 0;
  if (bVar2) {
    if (7 < uStack_70) {
      pppppuVar7 = (ushort *****)local_88;
      if ((0xfff < uStack_70 * 2 + 2) &&
         (pppppuVar7 = (ushort *****)local_88[-1],
         0x1f < (ulonglong)((longlong)local_88 + (-8 - (longlong)pppppuVar7)))) {
                    /* WARNING: Subroutine does not return */
        FUN_14002d050();
      }
      thunk_FUN_14002d0c8(pppppuVar7);
    }
    local_78 = _DAT_140055c10;
    uStack_70 = _UNK_140055c18;
    local_88 = (ushort ****)((ulonglong)local_88 & 0xffffffffffff0000);
  }
  if ((bVar1) && (7 < uStack_50)) {
    ppppuVar8 = (ushort ****)local_68;
    if ((0xfff < uStack_50 * 2 + 2) &&
       (ppppuVar8 = (ushort ****)local_68[-1],
       0x1f < (ulonglong)((longlong)local_68 + (-8 - (longlong)ppppuVar8)))) {
                    /* WARNING: Subroutine does not return */
      FUN_14002d050();
    }
    thunk_FUN_14002d0c8(ppppuVar8);
  }
  return param_1;
}

