// FUN_14003a1a0 @ 14003a1a0

ulonglong FUN_14003a1a0(ulonglong param_1,undefined2 *param_2,ulonglong param_3,ulonglong param_4,
                       longlong param_5,undefined4 *param_6,undefined8 param_7)

{
  undefined1 auVar1 [8];
  int iVar2;
  ulonglong uVar3;
  longlong lVar4;
  ulonglong uVar5;
  bool bVar6;
  undefined4 uVar7;
  undefined4 uVar8;
  undefined4 uVar9;
  undefined4 uVar10;
  longlong local_58 [2];
  undefined1 local_48;
  undefined4 local_40;
  undefined4 uStack_3c;
  undefined4 uStack_38;
  undefined4 uStack_34;
  char local_30;
  undefined1 local_2c [8];
  undefined4 local_24;
  char local_20;
  
  uVar5 = 0;
  local_58[0] = 0;
  local_48 = 0;
  local_30 = '\0';
  local_2c[4] = 0;
  auVar1 = local_2c;
  local_20 = '\0';
  if (param_6 == (undefined4 *)0x0) {
    uVar7 = PTR_PTR_1400716f8._0_4_;
    uVar8 = PTR_PTR_1400716f8._4_4_;
    uVar9 = PTR_DAT_140071700._0_4_;
    uVar10 = PTR_DAT_140071700._4_4_;
    if (DAT_140073fa4 == 0) goto LAB_14003a1fd;
  }
  else {
    uVar7 = *param_6;
    uVar8 = param_6[1];
    uVar9 = param_6[2];
    uVar10 = param_6[3];
LAB_14003a1fd:
    local_30 = '\x01';
    local_40 = uVar7;
    uStack_3c = uVar8;
    uStack_38 = uVar9;
    uStack_34 = uVar10;
  }
  if (param_5 == 0) {
LAB_14003a2f2:
    local_2c._0_5_ = 0x100000000;
    local_2c._0_4_ = 0x16;
    FUN_14002cf64((wchar_t *)0x0,(wchar_t *)0x0,(wchar_t *)0x0,0,0,local_58);
  }
  else {
    if (param_4 != 0) {
      if (param_2 != (undefined2 *)0x0) goto LAB_14003a237;
      goto LAB_14003a2f2;
    }
    if (param_2 == (undefined2 *)0x0) {
      local_2c = auVar1;
      if (param_3 == 0) goto LAB_14003a31e;
      goto LAB_14003a2f2;
    }
LAB_14003a237:
    if (param_3 == 0) goto LAB_14003a2f2;
    uVar5 = 0xffffffffffffffff;
    if (param_3 <= param_4) {
      uVar3 = FUN_1400354dc(param_1,param_2,param_3,param_5,local_58,param_7);
      param_2[param_3 - 1] = 0;
      if ((int)uVar3 != -2) goto LAB_14003a2b7;
      iVar2 = -2;
      if (param_4 == 0xffffffffffffffff) {
        bVar6 = local_2c[4] != '\0';
        if ((bVar6) && (local_2c._0_4_ == 0x22)) {
          local_2c = auVar1;
        }
        goto LAB_14003a31e;
      }
LAB_14003a2bb:
      *param_2 = 0;
      if (iVar2 == -2) {
        local_2c._0_5_ = 0x100000000;
        local_2c._0_4_ = 0x22;
        FUN_14002cf64((wchar_t *)0x0,(wchar_t *)0x0,(wchar_t *)0x0,0,0,local_58);
      }
      goto LAB_14003a31e;
    }
    uVar3 = FUN_1400354dc(param_1,param_2,param_4 + 1,param_5,local_58,param_7);
    if ((int)uVar3 != -2) {
LAB_14003a2b7:
      iVar2 = (int)uVar3;
      if (-1 < iVar2) {
        uVar5 = uVar3 & 0xffffffff;
        goto LAB_14003a31e;
      }
      goto LAB_14003a2bb;
    }
    bVar6 = local_2c[4] != '\0';
    if ((bVar6) && (local_2c._0_4_ == 0x22)) {
      local_2c = auVar1;
    }
  }
  uVar5 = 0xffffffffffffffff;
LAB_14003a31e:
  if (local_30 == '\x02') {
    *(uint *)(local_58[0] + 0x3a8) = *(uint *)(local_58[0] + 0x3a8) & 0xfffffffd;
  }
  if (local_2c[4] != '\0') {
    uVar7 = local_2c._0_4_;
    lVar4 = FUN_14002cc44(local_58);
    *(undefined4 *)(lVar4 + 0x20) = uVar7;
  }
  if (local_20 != '\0') {
    lVar4 = FUN_14002cc44(local_58);
    *(undefined4 *)(lVar4 + 0x24) = local_24;
  }
  return uVar5 & 0xffffffff;
}

