// FUN_140008f60 @ 140008f60

longlong *
FUN_140008f60(longlong *param_1,undefined8 *param_2,undefined8 *param_3,undefined8 *param_4)

{
  undefined8 *puVar1;
  undefined8 *local_138;
  ulonglong local_130;
  longlong local_118;
  undefined1 local_110 [128];
  undefined **local_90 [13];
  
  FUN_140002e14(&local_118,1);
  if (param_2 != param_3) {
    while( true ) {
      puVar1 = param_2;
      if (7 < (ulonglong)param_2[3]) {
        puVar1 = (undefined8 *)*param_2;
      }
      FUN_14000230c(&local_118,puVar1,param_2[2]);
      param_2 = param_2 + 4;
      if (param_2 == param_3) break;
      puVar1 = param_4;
      if (7 < (ulonglong)param_4[3]) {
        puVar1 = (undefined8 *)*param_4;
      }
      FUN_14000230c(&local_118,puVar1,param_4[2]);
    }
  }
  *param_1 = 0;
  param_1[1] = 0;
  param_1[2] = 0;
  param_1[3] = 7;
  *(undefined2 *)param_1 = 0;
  FUN_1400045c0((longlong)local_110,(longlong *)&local_138);
  if (local_138 != (undefined8 *)0x0) {
    FID_conflict_assign(param_1,local_138,local_130);
  }
  FUN_140003a14((longlong)local_90);
  local_90[0] = std::ios_base::vftable;
  std::ios_base::_Ios_base_dtor((ios_base *)local_90);
  return param_1;
}

