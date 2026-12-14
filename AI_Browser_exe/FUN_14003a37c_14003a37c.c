// FUN_14003a37c @ 14003a37c

ulonglong FUN_14003a37c(ulonglong param_1,undefined1 *param_2,ulonglong param_3,longlong param_4,
                       undefined4 *param_5,undefined8 param_6)

{
  ulonglong uVar1;
  longlong lVar2;
  ulonglong uVar3;
  undefined4 uVar4;
  undefined4 uVar5;
  undefined4 uVar6;
  undefined4 uVar7;
  longlong local_48 [2];
  undefined1 local_38;
  undefined4 local_30;
  undefined4 uStack_2c;
  undefined4 uStack_28;
  undefined4 uStack_24;
  char local_20;
  undefined4 local_1c;
  char local_18;
  undefined4 local_14;
  char local_10;
  
  local_48[0] = 0;
  local_38 = 0;
  local_20 = '\0';
  local_18 = '\0';
  local_10 = '\0';
  if (param_5 == (undefined4 *)0x0) {
    uVar4 = PTR_PTR_1400716f8._0_4_;
    uVar5 = PTR_PTR_1400716f8._4_4_;
    uVar6 = PTR_DAT_140071700._0_4_;
    uVar7 = PTR_DAT_140071700._4_4_;
    if (DAT_140073fa4 == 0) goto LAB_14003a3c9;
  }
  else {
    uVar4 = *param_5;
    uVar5 = param_5[1];
    uVar6 = param_5[2];
    uVar7 = param_5[3];
LAB_14003a3c9:
    local_20 = '\x01';
    local_30 = uVar4;
    uStack_2c = uVar5;
    uStack_28 = uVar6;
    uStack_24 = uVar7;
  }
  if (((param_4 == 0) || (param_2 == (undefined1 *)0x0)) || (param_3 == 0)) {
    local_1c = 0x16;
  }
  else {
    uVar1 = FUN_14003532c(param_1,param_2,param_3,param_4,local_48,param_6);
    uVar3 = uVar1 & 0xffffffff;
    if ((int)uVar1 < 0) {
      *param_2 = 0;
    }
    if ((int)uVar1 != -2) goto LAB_14003a43a;
    local_1c = 0x22;
  }
  local_18 = '\x01';
  FUN_14002cf64((wchar_t *)0x0,(wchar_t *)0x0,(wchar_t *)0x0,0,0,local_48);
  uVar3 = 0xffffffff;
LAB_14003a43a:
  uVar4 = local_1c;
  if (local_20 == '\x02') {
    *(uint *)(local_48[0] + 0x3a8) = *(uint *)(local_48[0] + 0x3a8) & 0xfffffffd;
  }
  if (local_18 != '\0') {
    lVar2 = FUN_14002cc44(local_48);
    *(undefined4 *)(lVar2 + 0x20) = uVar4;
  }
  if (local_10 != '\0') {
    lVar2 = FUN_14002cc44(local_48);
    *(undefined4 *)(lVar2 + 0x24) = local_14;
  }
  return uVar3;
}

