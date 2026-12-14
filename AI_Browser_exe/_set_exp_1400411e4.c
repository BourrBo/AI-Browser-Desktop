// _set_exp @ 1400411e4

/* Library Function - Single Match
    _set_exp
   
   Libraries: Visual Studio 2015 Release, Visual Studio 2017 Release, Visual Studio 2019 Release */

undefined8 _set_exp(undefined8 param_1,short param_2)

{
  undefined8 local_res18;
  
  local_res18 = CONCAT26((ushort)((ulonglong)param_1 >> 0x30) & 0x800f | (param_2 + 0x3fe) * 0x10,
                         (int6)param_1);
  return local_res18;
}

