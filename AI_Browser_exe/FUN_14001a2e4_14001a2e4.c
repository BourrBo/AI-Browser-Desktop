// FUN_14001a2e4 @ 14001a2e4

void FUN_14001a2e4(undefined8 param_1,undefined8 *param_2,undefined8 *param_3,longlong param_4,
                  longlong param_5,undefined8 *param_6,longlong param_7)

{
  ulonglong uVar1;
  
  uVar1 = param_5 * 2;
  FUN_140027850(param_2,param_3,uVar1);
  FUN_140027850((undefined8 *)(uVar1 + (longlong)param_2),param_6,param_7 * 2);
  FUN_140027850((undefined8 *)((longlong)param_2 + (param_5 + param_7) * 2),
                (undefined8 *)(uVar1 + (longlong)param_3),(param_4 - param_5) * 2 + 2);
  return;
}

