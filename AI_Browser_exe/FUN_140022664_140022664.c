// FUN_140022664 @ 140022664

undefined8 * FUN_140022664(undefined8 *param_1,undefined8 *param_2,char *param_3)

{
  ulonglong uVar1;
  size_t sVar2;
  undefined7 uVar3;
  undefined8 *puVar4;
  undefined1 local_res10;
  
  uVar3 = (undefined7)((ulonglong)param_2 >> 8);
  uVar1 = param_2[2];
  sVar2 = strlen(param_3);
  if (sVar2 <= 0x7fffffffffffffff - uVar1) {
    puVar4 = param_2;
    if (0xf < (ulonglong)param_2[3]) {
      puVar4 = (undefined8 *)*param_2;
    }
    FUN_1400229f4(param_1,CONCAT71(uVar3,local_res10),param_2,puVar4,uVar1,(undefined8 *)param_3,
                  sVar2);
    return param_1;
  }
                    /* WARNING: Subroutine does not return */
  FUN_140004dbc();
}

