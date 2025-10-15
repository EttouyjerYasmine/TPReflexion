/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package ma.projet.ext;

import ma.projet.dao.IDao;

/**
 *
 * @author hp
 */
public class DaoImpV2 implements IDao{
    @Override
    public double getValue(){
        return 100.00;
    }
}
