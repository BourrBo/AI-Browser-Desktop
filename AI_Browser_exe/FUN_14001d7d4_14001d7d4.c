// FUN_14001d7d4 @ 14001d7d4

/* WARNING: Function: __security_check_cookie replaced with injection: security_check_cookie */

void FUN_14001d7d4(ushort *param_1,undefined8 *param_2)

{
  undefined8 ***pppuVar1;
  undefined1 auStack_98 [32];
  uint local_78;
  uint local_70;
  uint local_68;
  uint local_60;
  uint local_58;
  undefined8 local_50;
  undefined4 local_48;
  undefined4 local_40;
  undefined8 **local_38 [2];
  ulonglong local_28;
  ulonglong local_20;
  ulonglong local_18;
  
  local_18 = DAT_140071348 ^ (ulonglong)auStack_98;
  local_40 = *(undefined4 *)(param_1 + 8);
  local_48 = *(undefined4 *)(param_1 + 10);
  local_50 = *(undefined8 *)(param_1 + 0xc);
  local_58 = (uint)param_1[7];
  local_60 = (uint)param_1[6];
  local_68 = (uint)param_1[5];
  local_70 = (uint)param_1[4];
  local_78 = (uint)param_1[3];
  FUN_140024a8c((longlong *)local_38,0x140057000,(ulonglong)*param_1,(ulonglong)param_1[1]);
  pppuVar1 = local_38;
  if (7 < local_20) {
    pppuVar1 = (undefined8 ***)local_38[0];
  }
  FID_conflict_append(param_2,pppuVar1,local_28);
  FID_conflict__Tidy_deallocate((longlong *)local_38);
  return;
}

