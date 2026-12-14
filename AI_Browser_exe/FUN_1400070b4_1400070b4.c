// FUN_1400070b4 @ 1400070b4

undefined8 * FUN_1400070b4(undefined8 *param_1,undefined8 *param_2,undefined8 *param_3)

{
  undefined8 *local_30;
  undefined1 local_28;
  undefined **local_20;
  longlong local_18 [2];
  
  if (0xf < (ulonglong)param_2[3]) {
    param_2 = (undefined8 *)*param_2;
  }
  local_20 = std::exception::vftable;
  local_18[0] = 0;
  local_18[1] = 0;
  local_28 = 1;
  local_30 = param_2;
  __std_exception_copy((longlong *)&local_30,local_18);
  local_20 = std::runtime_error::vftable;
  FUN_140002d94(param_1,(longlong *)&local_20,param_3);
  local_20 = std::exception::vftable;
  __std_exception_destroy(local_18);
  return param_1;
}

