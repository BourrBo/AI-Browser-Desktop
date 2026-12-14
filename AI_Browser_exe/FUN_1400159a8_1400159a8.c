// FUN_1400159a8 @ 1400159a8

/* WARNING: Function: __security_check_cookie replaced with injection: security_check_cookie */

undefined8 * FUN_1400159a8(undefined8 *param_1,byte *param_2,byte *param_3)

{
  LPVOID pvVar1;
  size_t sVar2;
  ulonglong uVar3;
  char *pcVar4;
  longlong lVar5;
  LPVOID pvVar6;
  undefined8 *****pppppuVar7;
  char *****pppppcVar8;
  undefined8 *puVar9;
  ulonglong uVar10;
  undefined1 auStack_1e8 [40];
  undefined8 *local_1c0;
  longlong local_1b8;
  undefined1 local_1b0 [8];
  uint auStack_1a8 [30];
  undefined **local_130 [13];
  undefined1 local_c8;
  undefined7 uStack_c7;
  ulonglong local_b8;
  ulonglong local_b0;
  undefined8 ****local_a8;
  undefined8 uStack_a0;
  ulonglong local_98;
  ulonglong local_90;
  undefined8 ****local_88;
  undefined8 uStack_80;
  ulonglong local_78;
  ulonglong local_70;
  char ****local_68;
  undefined8 uStack_60;
  char *local_58;
  ulonglong local_50;
  ulonglong local_48;
  
  local_48 = DAT_140071348 ^ (ulonglong)auStack_1e8;
  uVar10 = 0;
  local_68 = (char ****)0x0;
  uStack_60 = 0;
  local_58 = (char *)0x0;
  local_50 = 0;
  local_1c0 = param_1;
  sVar2 = strlen(";.,:!?");
  FUN_140001854(&local_68,(undefined8 *)";.,:!?",sVar2);
  local_88 = (undefined8 *****)0x0;
  uStack_80 = 0;
  local_78 = 0;
  local_70 = 0;
  sVar2 = strlen(" ");
  FUN_140001854(&local_88,(undefined8 *)&DAT_140056454,sVar2);
  local_a8 = (undefined8 *****)0x0;
  uStack_a0 = 0;
  local_98 = 0;
  local_90 = 0;
  sVar2 = strlen(". ");
  FUN_140001854(&local_a8,(undefined8 *)&DAT_140056458,sVar2);
  FUN_140013858(&local_1b8,1);
  lVar5 = (longlong)*(int *)(local_1b8 + 4);
  *(undefined4 *)((longlong)auStack_1a8 + lVar5 + 4) = 6;
  FUN_140005004((longlong)(local_1b0 + lVar5 + -8),*(uint *)((longlong)auStack_1a8 + lVar5));
  uVar3 = FUN_140016238(&local_1b8,param_2,0x20);
  if (uVar3 < *(ulonglong *)(param_2 + 0x10)) {
    if (0xf < *(ulonglong *)(param_2 + 0x18)) {
      param_2 = *(byte **)param_2;
    }
    pppppcVar8 = &local_68;
    if (0xf < local_50) {
      pppppcVar8 = (char *****)local_68;
    }
    if (local_58 != (char *)0x0) {
      pcVar4 = FUN_1400290b0((char *)pppppcVar8,param_2[uVar3],local_58);
      if ((pcVar4 != (char *)0x0) && ((longlong)pcVar4 - (longlong)pppppcVar8 != -1))
      goto LAB_140015b36;
    }
    pppppuVar7 = &local_a8;
    if (0xf < local_90) {
      pppppuVar7 = (undefined8 *****)local_a8;
    }
    FUN_14001309c(&local_1b8,pppppuVar7,local_98);
    uVar10 = local_98;
  }
  else {
LAB_140015b36:
    if (uVar3 != 0xffffffffffffffff) {
      pppppuVar7 = &local_88;
      if (0xf < local_70) {
        pppppuVar7 = (undefined8 *****)local_88;
      }
      FUN_14001309c(&local_1b8,pppppuVar7,local_78);
      uVar10 = local_78;
    }
  }
  lVar5 = FUN_140016238(&local_1b8,param_3,0x30);
  FUN_1400168b4((longlong)local_1b0,(longlong *)&local_c8);
  if ((lVar5 == -1) && (uVar10 != 0)) {
    *param_1 = 0;
    param_1[1] = 0;
    param_1[2] = 0;
    param_1[3] = 0;
    uVar3 = local_b8 - uVar10;
    if (local_b8 < local_b8 - uVar10) {
      uVar3 = local_b8;
    }
    puVar9 = (undefined8 *)&local_c8;
    if (0xf < local_b0) {
      puVar9 = (undefined8 *)CONCAT71(uStack_c7,local_c8);
    }
    FUN_140001854(param_1,puVar9,uVar3);
    if (0xf < local_b0) {
      pvVar1 = (LPVOID)CONCAT71(uStack_c7,local_c8);
      pvVar6 = pvVar1;
      if ((0xfff < local_b0 + 1) &&
         (pvVar6 = *(LPVOID *)((longlong)pvVar1 + -8),
         0x1f < (ulonglong)((longlong)pvVar1 + (-8 - (longlong)pvVar6)))) {
LAB_140015dc5:
                    /* WARNING: Subroutine does not return */
        FUN_14002d050();
      }
      thunk_FUN_14002d0c8(pvVar6);
    }
    local_b8 = 0;
    local_b0 = 0xf;
    local_c8 = 0;
    FUN_14001396c((longlong)local_130);
    local_130[0] = std::ios_base::vftable;
    std::ios_base::_Ios_base_dtor((ios_base *)local_130);
  }
  else {
    *param_1 = 0;
    param_1[1] = 0;
    param_1[2] = 0;
    param_1[3] = 0;
    puVar9 = (undefined8 *)&local_c8;
    if (0xf < local_b0) {
      puVar9 = (undefined8 *)CONCAT71(uStack_c7,local_c8);
    }
    FUN_140001a3c(param_1,puVar9,local_b8);
    if (0xf < local_b0) {
      pvVar1 = (LPVOID)CONCAT71(uStack_c7,local_c8);
      pvVar6 = pvVar1;
      if ((0xfff < local_b0 + 1) &&
         (pvVar6 = *(LPVOID *)((longlong)pvVar1 + -8),
         0x1f < (ulonglong)((longlong)pvVar1 + (-8 - (longlong)pvVar6)))) goto LAB_140015dc5;
      thunk_FUN_14002d0c8(pvVar6);
    }
    local_b8 = 0;
    local_b0 = 0xf;
    local_c8 = 0;
    FUN_14001396c((longlong)local_130);
    local_130[0] = std::ios_base::vftable;
    std::ios_base::_Ios_base_dtor((ios_base *)local_130);
  }
  if (0xf < local_90) {
    pppppuVar7 = (undefined8 *****)local_a8;
    if ((0xfff < local_90 + 1) &&
       (pppppuVar7 = (undefined8 *****)local_a8[-1],
       0x1f < (ulonglong)((longlong)local_a8 + (-8 - (longlong)pppppuVar7)))) {
                    /* WARNING: Subroutine does not return */
      FUN_14002d050();
    }
    thunk_FUN_14002d0c8(pppppuVar7);
  }
  local_a8 = (undefined8 ****)((ulonglong)local_a8 & 0xffffffffffffff00);
  local_90 = 0xf;
  local_98 = 0;
  if (0xf < local_70) {
    pppppuVar7 = (undefined8 *****)local_88;
    if ((0xfff < local_70 + 1) &&
       (pppppuVar7 = (undefined8 *****)local_88[-1],
       0x1f < (ulonglong)((longlong)local_88 + (-8 - (longlong)pppppuVar7)))) {
                    /* WARNING: Subroutine does not return */
      FUN_14002d050();
    }
    thunk_FUN_14002d0c8(pppppuVar7);
  }
  local_88 = (undefined8 ****)((ulonglong)local_88 & 0xffffffffffffff00);
  local_70 = 0xf;
  local_78 = 0;
  if (0xf < local_50) {
    pppppcVar8 = (char *****)local_68;
    if ((0xfff < local_50 + 1) &&
       (pppppcVar8 = (char *****)local_68[-1],
       (char *)0x1f < (char *)((longlong)local_68 + (-8 - (longlong)pppppcVar8)))) {
                    /* WARNING: Subroutine does not return */
      FUN_14002d050();
    }
    thunk_FUN_14002d0c8(pppppcVar8);
  }
  return param_1;
}

