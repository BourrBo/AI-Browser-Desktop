// FUN_14000ee8c @ 14000ee8c

longlong *
FUN_14000ee8c(undefined8 param_1,longlong *param_2,longlong *param_3,longlong *param_4,
             longlong param_5,uint *param_6,uint *param_7)

{
  longlong lVar1;
  longlong lVar2;
  longlong *plVar3;
  uint local_res10 [6];
  longlong local_38;
  longlong lStack_30;
  longlong local_28;
  longlong lStack_20;
  longlong local_18 [2];
  
  local_38 = *param_4;
  lStack_30 = param_4[1];
  local_28 = *param_3;
  lStack_20 = param_3[1];
  plVar3 = FUN_14000f018(param_1,local_18,&local_28,&local_38,param_5,param_6,local_res10);
  lVar1 = *plVar3;
  lVar2 = plVar3[1];
  *param_7 = local_res10[0];
  *param_2 = lVar1;
  param_2[1] = lVar2;
  return param_2;
}

