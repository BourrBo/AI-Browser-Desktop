// FUN_14000f334 @ 14000f334

longlong *
FUN_14000f334(undefined8 param_1,longlong *param_2,longlong *param_3,longlong *param_4,
             longlong param_5,uint *param_6,double *param_7)

{
  longlong lVar1;
  longlong *plVar2;
  double local_res10 [3];
  longlong local_38;
  longlong lStack_30;
  longlong local_28;
  longlong lStack_20;
  longlong local_18 [2];
  
  local_38 = *param_4;
  lStack_30 = param_4[1];
  local_28 = *param_3;
  lStack_20 = param_3[1];
  plVar2 = FUN_14000f230(param_1,local_18,&local_28,&local_38,param_5,param_6,local_res10);
  lVar1 = plVar2[1];
  *param_2 = *plVar2;
  param_2[1] = lVar1;
  *param_7 = local_res10[0];
  return param_2;
}

