// FUN_140015eb8 @ 140015eb8

/* WARNING: Function: __security_check_cookie replaced with injection: security_check_cookie */

longlong * FUN_140015eb8(longlong *param_1,longlong *param_2,undefined8 *param_3)

{
  undefined8 *puVar1;
  char *pcVar2;
  longlong *plVar3;
  undefined8 *puVar4;
  undefined1 auStack_268 [40];
  longlong *local_240;
  longlong local_238 [17];
  undefined **local_1b0 [13];
  longlong local_148;
  undefined1 local_140 [128];
  undefined **local_c0 [13];
  longlong local_58 [4];
  ulonglong local_38;
  
  local_38 = DAT_140071348 ^ (ulonglong)auStack_268;
  local_240 = param_1;
  FUN_140013858(&local_148,1);
  puVar1 = (undefined8 *)FUN_140015710(local_58,param_3);
  FUN_140002e14(local_238,1);
  puVar4 = puVar1;
  if (7 < (ulonglong)puVar1[3]) {
    puVar4 = (undefined8 *)*puVar1;
  }
  FUN_14000230c(local_238,puVar4,puVar1[2]);
  pcVar2 = (char *)(**(code **)(*param_2 + 8))(param_2);
  plVar3 = FUN_140013bfc(&local_148,(longlong)local_238);
  plVar3 = FUN_140012e50(plVar3,"(");
  plVar3 = FUN_140013a40(plVar3,*(undefined4 *)(param_3 + 2));
  plVar3 = FUN_140012e50(plVar3,") at ");
  plVar3 = FUN_140012e50(plVar3,(char *)param_3[1]);
  plVar3 = FUN_140012e50(plVar3,"(): ");
  FUN_140012e50(plVar3,pcVar2);
  FUN_140003a14((longlong)local_1b0);
  local_1b0[0] = std::ios_base::vftable;
  std::ios_base::_Ios_base_dtor((ios_base *)local_1b0);
  FID_conflict__Tidy_deallocate(local_58);
  FUN_1400168b4((longlong)local_140,param_1);
  FUN_14001396c((longlong)local_c0);
  local_c0[0] = std::ios_base::vftable;
  std::ios_base::_Ios_base_dtor((ios_base *)local_c0);
  return param_1;
}

