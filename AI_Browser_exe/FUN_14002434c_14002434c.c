// FUN_14002434c @ 14002434c

/* WARNING: Function: __security_check_cookie replaced with injection: security_check_cookie */

undefined8 *
FUN_14002434c(undefined8 *param_1,undefined8 *param_2,short *param_3,undefined8 *param_4)

{
  ulonglong uVar1;
  undefined8 *puVar2;
  ulonglong uVar3;
  undefined8 ***pppuVar4;
  short *psVar5;
  undefined1 auStackY_a8 [32];
  undefined8 **local_68;
  undefined8 uStack_60;
  ulonglong local_58;
  ulonglong local_50;
  ulonglong local_48;
  
  local_48 = DAT_140071348 ^ (ulonglong)auStackY_a8;
  if (*(longlong *)(param_3 + 8) == 0) {
    *param_1 = 0;
    param_1[1] = 0;
    param_1[2] = 0;
    param_1[3] = 0;
    puVar2 = param_2;
    if (7 < (ulonglong)param_2[3]) {
      puVar2 = (undefined8 *)*param_2;
    }
    FUN_140001b00(param_1,puVar2,param_2[2]);
  }
  else {
    local_68 = (undefined8 ***)0x0;
    uStack_60 = 0;
    local_58 = 0;
    local_50 = 0;
    puVar2 = param_2;
    if (7 < (ulonglong)param_2[3]) {
      puVar2 = (undefined8 *)*param_2;
    }
    FUN_140001b00(&local_68,puVar2,param_2[2]);
    uVar3 = 0;
    while( true ) {
      psVar5 = param_3;
      if (7 < *(ulonglong *)(param_3 + 0xc)) {
        psVar5 = *(short **)param_3;
      }
      pppuVar4 = &local_68;
      if (7 < local_50) {
        pppuVar4 = (undefined8 ***)local_68;
      }
      uVar1 = *(ulonglong *)(param_3 + 8);
      uVar3 = FUN_14001cd0c((longlong)pppuVar4,local_58,uVar3,psVar5,uVar1);
      if (uVar3 == 0xffffffffffffffff) break;
      FUN_140024134(&local_68,uVar3,uVar1);
      puVar2 = param_4;
      if (7 < (ulonglong)param_4[3]) {
        puVar2 = (undefined8 *)*param_4;
      }
      FUN_14001b47c(&local_68,uVar3,puVar2,param_4[2]);
      uVar3 = uVar3 + param_4[2];
    }
    *param_1 = 0;
    param_1[1] = 0;
    param_1[2] = 0;
    param_1[3] = 0;
    FUN_140027850(param_1,&local_68,0x20);
  }
  return param_1;
}

