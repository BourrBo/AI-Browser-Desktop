// FUN_140015188 @ 140015188

/* WARNING: Function: __security_check_cookie replaced with injection: security_check_cookie */

undefined8 *
FUN_140015188(undefined8 param_1,undefined8 *param_2,undefined4 *param_3,longlong param_4,
             byte param_5,undefined8 param_6)

{
  int iVar1;
  undefined1 auStackY_b8 [32];
  undefined4 local_78;
  undefined4 uStack_74;
  undefined4 uStack_70;
  undefined4 uStack_6c;
  wchar_t local_68 [32];
  ulonglong local_28;
  
  local_28 = DAT_140071348 ^ (ulonglong)auStackY_b8;
  local_78 = *param_3;
  uStack_74 = param_3[1];
  uStack_70 = param_3[2];
  uStack_6c = param_3[3];
  iVar1 = FID_conflict__sprintf_p(local_68,0x40,L"瀥",param_6);
  FUN_140014588(param_1,param_2,(undefined8 *)&local_78,param_4,param_5,(char *)local_68,
                (longlong)iVar1);
  return param_2;
}

