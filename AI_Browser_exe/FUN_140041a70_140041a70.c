// FUN_140041a70 @ 140041a70

void FUN_140041a70(undefined8 param_1,undefined4 param_2,undefined8 param_3,undefined8 param_4)

{
  FARPROC pFVar1;
  undefined8 local_res8;
  undefined1 local_28 [4];
  int local_24 [3];
  undefined8 *local_18 [2];
  
  local_res8 = param_1;
  pFVar1 = FUN_14004172c(2,"EnumSystemLocalesEx",(uint *)&DAT_140060ba8,
                         (uint *)"EnumSystemLocalesEx");
  if (pFVar1 == (FARPROC)0x0) {
    local_18[0] = &local_res8;
    local_24[0] = 4;
    local_24[1] = 4;
    operator()<>(local_28,local_24 + 1,local_18,local_24);
  }
  else {
    (*(code *)PTR__guard_dispatch_icall_1400553c8)(local_res8,param_2,param_3,param_4);
  }
  return;
}

