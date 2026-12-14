// FUN_14002bfe0 @ 14002bfe0

/* WARNING: Function: __security_check_cookie replaced with injection: security_check_cookie */

void FUN_14002bfe0(longlong *param_1,ulonglong *param_2,longlong param_3,int param_4)

{
  ulonglong *puVar1;
  uint uVar2;
  uint *puVar3;
  ulonglong uVar4;
  int iVar5;
  longlong lVar6;
  uint uVar7;
  byte *pbVar8;
  ulonglong *puVar9;
  longlong lVar10;
  undefined1 auStackY_138 [32];
  uint *local_108;
  ulonglong uStack_100;
  uint local_f8;
  int local_f4;
  int local_f0;
  uint *local_e8;
  ulonglong local_e0;
  longlong *local_d8;
  undefined8 local_d0;
  longlong *local_c8;
  ulonglong *local_c0;
  ulonglong *local_b8;
  uint local_b0;
  uint uStack_ac;
  uint uStack_a8;
  uint uStack_a4;
  uint *local_a0;
  ulonglong local_98;
  uint *local_88;
  ulonglong uStack_80;
  uint local_78 [2];
  ulonglong local_70;
  ulonglong local_58;
  
  local_58 = DAT_140071348 ^ (ulonglong)auStackY_138;
  local_f0 = param_4;
  local_d8 = param_1;
  local_c8 = param_1;
  local_d0 = _GetImageBase();
  iVar5 = FUN_1400296f8(param_3,param_2);
  puVar1 = param_2 + 9;
  local_c0 = puVar1;
  if ((int)*puVar1 == 0) {
    lVar6 = FUN_1400294bc();
    if (*(int *)(lVar6 + 0x78) != -2) {
      lVar6 = FUN_1400294bc();
      iVar5 = *(int *)(lVar6 + 0x78);
      lVar6 = FUN_1400294bc();
      *(undefined4 *)(lVar6 + 0x78) = 0xfffffffe;
    }
  }
  else {
    lVar6 = FUN_1400294bc();
    if (*(int *)(lVar6 + 0x78) != -2) {
                    /* WARNING: Subroutine does not return */
      FUN_14003c6dc();
    }
    iVar5 = (int)*puVar1 + -2;
  }
  lVar6 = FUN_1400294bc();
  *(int *)(lVar6 + 0x30) = *(int *)(lVar6 + 0x30) + 1;
  puVar9 = param_2 + 1;
  if (*(int *)(param_3 + 8) == 0) {
    local_78[0] = 0;
  }
  else {
    pbVar8 = (byte *)((longlong)*(int *)(param_3 + 8) + *puVar9);
    uVar7 = *pbVar8 & 0xf;
    local_70 = (longlong)pbVar8 - (longlong)(char)(&DAT_140059588)[uVar7];
    local_78[0] = *(uint *)(local_70 - 4) >> ((&DAT_140059598)[uVar7] & 0x1f);
  }
  local_108 = local_78;
  local_e8 = local_78;
  uStack_100 = local_70;
  local_e0 = local_70;
  local_b8 = puVar9;
  FUN_14002c5a4((int *)local_78,iVar5,param_4,(longlong *)&local_108,(longlong *)&local_e8);
  while( true ) {
    uVar4 = uStack_100;
    local_a0 = local_78;
    local_98 = local_70;
    if ((uStack_100 < local_70) || (uStack_100 <= local_e0)) break;
    FUN_14002c4ec((longlong)local_108,(longlong *)&uStack_100);
    puVar3 = local_108;
    local_b0 = local_108[4];
    uVar7 = local_108[5];
    uVar2 = local_108[6];
    uStack_a4 = local_108[7];
    local_88 = local_108;
    uStack_80 = uVar4;
    uStack_100 = uVar4;
    uStack_ac = uVar7;
    uStack_a8 = uVar2;
    FUN_14002c4ec((longlong)local_108,(longlong *)&uStack_100);
    uStack_100 = uVar4 - puVar3[4];
    iVar5 = FUN_14002c674((longlong *)&local_e8,param_4,(longlong)&local_88,iVar5,
                          (longlong *)&local_108);
    local_f8 = 0;
    if (uVar7 != 0) {
      local_f8 = uVar2;
    }
    local_f4 = iVar5;
    if (local_f8 != 0) {
      *(int *)puVar1 = iVar5 + 2;
      if (uVar7 - 1 < 2) {
        lVar6 = *local_d8;
        if (uVar7 == 2) {
          lVar10 = *(longlong *)((ulonglong)uStack_a4 + lVar6);
        }
        else {
          lVar10 = (ulonglong)uStack_a4 + lVar6;
        }
        _CallSettingFrameEncoded((longlong)(int)local_f8 + *puVar9,lVar6,lVar10);
      }
      else {
        _CallSettingFrame();
      }
      _SetImageBase(local_d0);
    }
  }
  lVar6 = FUN_1400294bc();
  if (0 < *(int *)(lVar6 + 0x30)) {
    lVar6 = FUN_1400294bc();
    *(int *)(lVar6 + 0x30) = *(int *)(lVar6 + 0x30) + -1;
  }
  return;
}

